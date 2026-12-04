package com.itera.pam.p10

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val ringkasan: String,
    val kategori: String,
    val prioritas: String,
    val langkahAwal: List<String>,
    val pertanyaanLanjutan: List<String>,
)

@Serializable
data class Skema(
    val type: String,
    val description: String? = null,
    val properties: Map<String, Skema>? = null,
    val items: Skema? = null,
    val required: List<String>? = null,
    val enum: List<String>? = null,
)

@Serializable
data class GeminiDto(val candidates: List<GeminiCandidate> = emptyList())

@Serializable
data class GeminiCandidate(val content: GeminiContent? = null)

@Serializable
data class GeminiContent(val parts: List<GeminiPart> = emptyList())

@Serializable
data class GeminiPart(val text: String? = null)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "ringkasan" to Skema("STRING", "Ringkasan netral tanpa identitas pelapor."),
        "kategori" to Skema("STRING", enum = listOf("Fasilitas", "Akademik", "Keamanan", "Kebersihan", "Lainnya")),
        "prioritas" to Skema("STRING", enum = listOf("Rendah", "Sedang", "Tinggi")),
        "langkahAwal" to Skema("ARRAY", items = Skema("STRING")),
        "pertanyaanLanjutan" to Skema("ARRAY", items = Skema("STRING")),
    ),
    required = listOf("ringkasan", "kategori", "prioritas", "langkahAwal", "pertanyaanLanjutan"),
)

/** JSON Schema kecil yang dipakai Gemini sebagai responseSchema. */
fun SKEMA_SARAN_json(): String = buildString {
    append("{\"type\":\"OBJECT\",\"properties\":{")
    append("\"ringkasan\":{\"type\":\"STRING\"},")
    append("\"kategori\":{\"type\":\"STRING\",\"enum\":[\"Fasilitas\",\"Akademik\",\"Keamanan\",\"Kebersihan\",\"Lainnya\"]},")
    append("\"prioritas\":{\"type\":\"STRING\",\"enum\":[\"Rendah\",\"Sedang\",\"Tinggi\"]},")
    append("\"langkahAwal\":{\"type\":\"ARRAY\",\"items\":{\"type\":\"STRING\"}},")
    append("\"pertanyaanLanjutan\":{\"type\":\"ARRAY\",\"items\":{\"type\":\"STRING\"}}},")
    append("\"required\":[\"ringkasan\",\"kategori\",\"prioritas\",\"langkahAwal\",\"pertanyaanLanjutan\"]}")
}
