package com.itera.pam.p8

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p8.ui.LaporKampusMenuList
import com.itera.pam.p8.ui.LaporKampusScreenShell
import com.itera.pam.p8.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P8", "Fitur Khusus Platform & Izin"),
    Getar("Getar Perangkat", "expect/actual lintas platform"),
    Kamera("Foto Bukti Laporan", "Izin runtime khusus Android"),
    Palsu("Interface dan Versi Palsu", "Untuk latihan dan unit test")
}

@Composable
fun App() {
    var screen by remember { mutableStateOf(Screen.Menu) }
    LaporKampusScreenShell(
        title = screen.title,
        subtitle = screen.subtitle,
        canNavigateBack = screen != Screen.Menu,
        onBack = { screen = Screen.Menu }
    ) {
        when (screen) {
            Screen.Menu -> LaporKampusMenuList(
                moduleTitle = "Pertemuan 8: Fitur Platform",
                moduleSubtitle = "Hezkiel Rajani Aritonang • 123140118\nIzin kamera, API platform, dan pengujian dengan implementasi palsu.",
                items = listOf(
                    MenuItemData("HANDS-ON 1", "Getar Perangkat", "Implementasi Android, iOS, dan desktop", Icons.Default.Notifications) { screen = Screen.Getar },
                    MenuItemData("HANDS-ON 2", "Izin & Foto Bukti", "Tiga jalur izin kamera dan shortcut Pengaturan", Icons.Default.Lock) { screen = Screen.Kamera },
                    MenuItemData("HANDS-ON 3", "Interface dan Fake", "PemberitahuPalsu menyimpan pesan", Icons.AutoMirrored.Filled.List) { screen = Screen.Palsu },
                )
            )
            Screen.Getar -> GetarScreen()
            Screen.Kamera -> KameraScreen()
            Screen.Palsu -> FakeScreen()
        }
    }
}

@Composable
private fun GetarScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Platform aktif: ${getPlatformName()}")
        Text("Android/iOS menjalankan haptics; desktop mencetak pesan no-op.")
        Button(onClick = { vibrate() }) { Text("Getar") }
    }
}

@Composable
private fun KameraScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Izin kamera: ${if (hasCameraPermission()) "sudah diberikan" else "belum diberikan"}")
        TombolFoto()
    }
}

@Composable
private fun FakeScreen() {
    val pemberitahu = remember { PemberitahuPalsu() }
    val penggetar = remember { PenggetarPalsu() }
    var hasil by remember { mutableStateOf("Belum ada pesan uji.") }
    Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("PemberitahuPalsu menyimpan setiap pesan di mutableListOf<String>().")
        Button(onClick = {
            pemberitahu.tampilkan("Laporan berhasil disimpan")
            hasil = "Pesan tercatat: ${pemberitahu.pesanTerkirim.joinToString()}"
        }) { Text("Kirim pesan uji") }
        Button(onClick = {
            penggetar.getar()
            hasil = "Getar palsu dipanggil ${penggetar.jumlahGetar} kali."
        }) { Text("Uji interface penggetar palsu") }
        Text(hasil)
    }
}
