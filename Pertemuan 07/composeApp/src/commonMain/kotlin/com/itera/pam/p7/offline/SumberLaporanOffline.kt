package com.itera.pam.p7.offline

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.Laporan
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class PostDto(val userId: Int, val id: Int = 0, val title: String, val body: String)

@Serializable
data class PostBaruDto(val userId: Int = 1, val title: String, val body: String)

fun PostDto.keLaporan(): Laporan = Laporan(
    id = id.toLong(),
    judul = title,
    lokasi = "Kampus",
    deskripsi = body,
    status = "Menunggu"
)

fun Throwable.pesanUntuk(): String = message?.takeIf { it.isNotBlank() } ?: "Koneksi gagal. Periksa internet lalu coba lagi."

fun buatClient(): HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

class ApiLaporan(private val client: HttpClient = buatClient()) {
    suspend fun semua(): List<PostDto> = client.get("https://jsonplaceholder.typicode.com/posts").body()

    suspend fun byId(id: Int): PostDto = client.get("https://jsonplaceholder.typicode.com/posts/$id").body()

    suspend fun kirim(judul: String, deskripsi: String): PostDto = client.post("https://jsonplaceholder.typicode.com/posts") {
        contentType(ContentType.Application.Json)
        setBody(PostBaruDto(title = judul, body = deskripsi))
    }.body()
}

class SumberLaporanJaringan(
    private val database: AppDatabase,
    private val api: ApiLaporan = ApiLaporan()
) {
    suspend fun segarkan(): Int {
        val hasil = api.semua()
        database.transaction {
            hasil.forEach { item ->
                val laporan = item.keLaporan()
                database.laporanQueries.simpan(laporan.id, laporan.judul, laporan.lokasi, laporan.deskripsi, laporan.status)
            }
        }
        return hasil.size
    }

    suspend fun kirim(judul: String, lokasi: String, deskripsi: String): String {
        api.kirim(judul, deskripsi)
        val nextId = (database.laporanQueries.semua().executeAsList().maxOfOrNull { it.id } ?: 0L) + 1L
        database.laporanQueries.simpan(nextId, judul, lokasi, deskripsi, "Menunggu")
        return "Laporan terkirim"
    }
}

class SumberLaporanOffline(private val database: AppDatabase) {
    private val jaringan = SumberLaporanJaringan(database)

    fun pantauSemua(): Flow<List<Laporan>> = database.laporanQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)

    suspend fun segarkan(): Int = jaringan.segarkan()

    suspend fun kirim(judul: String, lokasi: String, deskripsi: String): String =
        jaringan.kirim(judul, lokasi, deskripsi)

    fun simpanDraf(judul: String, lokasi: String, deskripsi: String) {
        database.drafQueries.simpan(1L, judul, lokasi, deskripsi)
    }

    fun ambilDraf() = database.drafQueries.byId(1L).executeAsOneOrNull()

    fun hapusDraf() = database.drafQueries.hapus(1L)
}
