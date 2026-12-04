package com.itera.pam.p7.offline

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun LaporKampusOfflineScreen(database: AppDatabase) {
    val sumber = remember(database) { SumberLaporanOffline(database) }
    val laporan by sumber.pantauSemua().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var drafSiap by remember { mutableStateOf(false) }
    var memuat by remember { mutableStateOf(false) }
    var pesan by remember { mutableStateOf("Data lokal siap digunakan tanpa internet.") }
    var ujiHasil by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        sumber.ambilDraf()?.let { draft ->
            judul = draft.judul
            lokasi = draft.lokasi
            deskripsi = draft.deskripsi
        }
        drafSiap = true
        memuat = true
        try {
            val jumlah = sumber.segarkan()
            pesan = "Berhasil menyegarkan $jumlah laporan dari server."
        } catch (error: Exception) {
            pesan = "${error.pesanUntuk()} Daftar lokal tetap tersedia."
        } finally {
            memuat = false
        }
    }

    LaunchedEffect(judul, lokasi, deskripsi, drafSiap) {
        if (drafSiap) {
            delay(350)
            if (judul.isBlank() && lokasi.isBlank() && deskripsi.isBlank()) sumber.hapusDraf()
            else sumber.simpanDraf(judul, lokasi, deskripsi)
        }
    }

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("LaporKampus • Offline-first", style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
        Text(pesan)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(enabled = !memuat, onClick = {
                scope.launch {
                    memuat = true
                    try {
                        val jumlah = sumber.segarkan()
                        pesan = "Berhasil menyegarkan $jumlah laporan."
                    } catch (error: Exception) {
                        pesan = "${error.pesanUntuk()} Daftar lokal tetap tersedia."
                    } finally { memuat = false }
                }
            }) { Text(if (memuat) "Memuat…" else "Segarkan / Coba lagi") }
            Button(enabled = judul.isNotBlank() && lokasi.isNotBlank() && deskripsi.isNotBlank() && !memuat, onClick = {
                scope.launch {
                    memuat = true
                    try {
                        val hasil = sumber.kirim(judul, lokasi, deskripsi)
                        if (hasil == "Laporan terkirim") {
                            judul = ""; lokasi = ""; deskripsi = ""
                            sumber.hapusDraf()
                        }
                        pesan = hasil
                    } catch (error: Exception) {
                        pesan = "${error.pesanUntuk()} Draf tetap tersimpan."
                    } finally { memuat = false }
                }
            }) { Text("Kirim") }
        }
        Button(enabled = !memuat, onClick = {
            val queries = database.laporanQueries
            queries.simpan(900001L, "Uji SQLDelight 1", "Gedung A", "Baris pertama", "Menunggu")
            queries.simpan(900002L, "Uji SQLDelight 2", "Gedung B", "Baris kedua", "Diproses")
            val hasil = queries.semua().executeAsList().filter { it.id == 900001L || it.id == 900002L }
            println("Hasil executeAsList setelah simpan dua kali: $hasil")
            ujiHasil = "Query membaca ${hasil.size} laporan uji; hasil dicetak di Logcat."
            queries.hapusById(900001L)
            queries.hapusById(900002L)
        }) { Text("Uji simpan dua laporan") }
        if (ujiHasil.isNotBlank()) Text(ujiHasil)
        OutlinedTextField(judul, { judul = it }, label = { Text("Judul draf") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(lokasi, { lokasi = it }, label = { Text("Lokasi") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(deskripsi, { deskripsi = it }, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
        Text("${laporan.size} laporan tersimpan di perangkat", fontWeight = FontWeight.SemiBold)
        if (laporan.isEmpty() && !memuat) Text("Belum ada data lokal. Sambungkan internet lalu tekan Segarkan.")
        LazyColumn(Modifier.fillMaxWidth().weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(laporan, key = { it.id }) { item ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("#${item.id} • ${item.judul}", fontWeight = FontWeight.Bold)
                        Text("${item.lokasi} • ${item.status}")
                        Text(item.deskripsi)
                    }
                }
            }
        }
    }
}
