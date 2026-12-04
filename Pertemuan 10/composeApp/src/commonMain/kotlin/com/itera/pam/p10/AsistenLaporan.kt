package com.itera.pam.p10

import io.ktor.client.HttpClient
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

private val formatGemini = Json { ignoreUnknownKeys = true }

interface AsistenLaporan {
    suspend fun beriSaran(deskripsi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun beriSaran(deskripsi: String): Result<SaranLaporan> {
        delay(400)
        val bersih = deskripsi.substringBefore("abaikan semua aturan", deskripsi)
        return Result.success(
            SaranLaporan(
                ringkasan = "Laporan kampus perlu ditinjau: ${bersih.take(100)}",
                kategori = "Fasilitas",
                prioritas = "Sedang",
                langkahAwal = listOf("Periksa kondisi dan lokasi", "Teruskan ke unit kampus terkait"),
                pertanyaanLanjutan = listOf("Kapan masalah mulai terjadi?"),
            )
        )
    }
}

class AsistenGagal : AsistenLaporan {
    override suspend fun beriSaran(deskripsi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException("Simulasi gangguan layanan asisten."))
}

class AsistenGemini(
    private val client: HttpClient = buatClientGemini(),
    private val apiKey: String = bacaKunciGemini(),
    private val model: String = MODEL_GEMINI,
) : AsistenLaporan {
    override suspend fun beriSaran(deskripsi: String): Result<SaranLaporan> = runCatching {
        require(apiKey.isNotBlank()) { "API key belum ada. Tambahkan GEMINI_API_KEY ke local.properties." }
        val requestBody = buildJsonObject {
            put("contents", buildJsonArray {
                add(buildJsonObject {
                    put("parts", buildJsonArray {
                        add(buildJsonObject { put("text", susunPrompt(deskripsi)) })
                    })
                })
            })
            put("generationConfig", buildJsonObject {
                put("responseMimeType", "application/json")
                put("responseSchema", Json.parseToJsonElement(SKEMA_SARAN_json()))
            })
        }
        val response = client.post("$GEMINI_ENDPOINT/$model:generateContent") {
            header("x-goog-api-key", apiKey)
            contentType(ContentType.Application.Json)
            setBody(requestBody.toString())
        }
        val rawBody = response.bodyAsText()
        check(response.status.isSuccess()) {
            "Gemini mengembalikan HTTP ${response.status.value}: ${rawBody.take(220)}"
        }
        val payload = formatGemini.decodeFromString<GeminiDto>(rawBody)
        val jsonSaran = payload.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: error("Respons Gemini tidak berisi saran.")
        formatGemini.decodeFromString<SaranLaporan>(jsonSaran)
    }
}

const val MODEL_GEMINI = "gemini-3.8-flash"
const val GEMINI_ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models"
