package com.itera.pam.p9

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.ui.LaporKampusTheme
import kotlinx.coroutines.launch

private enum class Mode(val label: String) { Fake("Demo lokal"), Gemini("Gemini API"), Failure("Simulasi gagal") }
private sealed interface SaranState {
    data object Kosong : SaranState
    data object Memuat : SaranState
    data class Berhasil(val value: SaranLaporan) : SaranState
    data class Gagal(val pesan: String) : SaranState
}

@Composable
fun App() {
    LaporKampusTheme {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { AsistenScreen() }
    }
}

@Composable
private fun AsistenScreen() {
    var mode by remember { mutableStateOf(Mode.Fake) }
    var laporan by remember { mutableStateOf("Lampu di koridor gedung kuliah sering padam pada malam hari.") }
    var state by remember { mutableStateOf<SaranState>(SaranState.Kosong) }
    val scope = rememberCoroutineScope()
    val provider: AsistenLaporan = remember(mode) {
        when (mode) {
            Mode.Fake -> AsistenPalsu()
            Mode.Gemini -> AsistenGemini()
            Mode.Failure -> AsistenGagal()
        }
    }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("LaporKampus", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Text("Asisten laporan", style = MaterialTheme.typography.headlineMedium)
        Text("Hezkiel Rajani Aritonang · 123140118", style = MaterialTheme.typography.bodyMedium)
        Text("Tulis masalah kampus tanpa nama, NIM, nomor kontak, atau identitas lain.")
        Card(shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Sumber saran", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Mode.entries.forEach { option ->
                        FilterChip(selected = mode == option, onClick = { mode = option }, label = { Text(option.label) })
                    }
                }
                OutlinedTextField(
                    value = laporan,
                    onValueChange = { laporan = it; state = SaranState.Kosong },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    label = { Text("Deskripsi laporan") },
                )
                Button(
                    enabled = laporan.isNotBlank() && state !is SaranState.Memuat,
                    onClick = {
                        state = SaranState.Memuat
                        scope.launch {
                            state = provider.beriSaran(laporan.trim())
                                .fold({ SaranState.Berhasil(it) }, { SaranState.Gagal(it.message ?: "Terjadi kesalahan.") })
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) { Text("Tinjau laporan") }
            }
        }
        when (val result = state) {
            SaranState.Kosong -> InfoCard("Belum ada saran", "Kirim deskripsi untuk melihat ringkasan dan langkah awal.")
            SaranState.Memuat -> Card { Row(Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                CircularProgressIndicator()
                Text("Menyiapkan saran…", modifier = Modifier.padding(top = 10.dp))
            } }
            is SaranState.Gagal -> InfoCard("Saran tidak tersedia", result.pesan)
            is SaranState.Berhasil -> SaranCard(result.value)
        }
        if (mode == Mode.Gemini && bacaKunciGemini().isBlank()) {
            Text("Gemini belum dikonfigurasi. Aplikasi tetap bisa dicoba dengan Demo lokal.", color = MaterialTheme.colorScheme.secondary)
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun InfoCard(title: String, detail: String) {
    Card(shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(detail, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun SaranCard(saran: SaranLaporan) {
    Card(shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Saran awal", style = MaterialTheme.typography.titleLarge)
            Text(saran.ringkasan)
            Text("${saran.kategori} · Prioritas ${saran.prioritas}", color = MaterialTheme.colorScheme.primary)
            Text("Langkah berikutnya", style = MaterialTheme.typography.titleSmall)
            saran.langkahAwal.forEach { Text("• $it") }
            Text("Perlu diklarifikasi", style = MaterialTheme.typography.titleSmall)
            saran.pertanyaanLanjutan.forEach { Text("• $it") }
        }
    }
}
