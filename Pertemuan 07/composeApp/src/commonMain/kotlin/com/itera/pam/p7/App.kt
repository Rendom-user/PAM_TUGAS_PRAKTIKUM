package com.itera.pam.p7

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.latihan.Handson1Screen
import com.itera.pam.p7.latihan.Handson2Screen
import com.itera.pam.p7.latihan.Handson3Screen
import com.itera.pam.p7.offline.LaporKampusOfflineScreen
import com.itera.pam.p7.ui.LaporKampusMenuList
import com.itera.pam.p7.ui.LaporKampusScreenShell
import com.itera.pam.p7.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P7", "Penyimpanan Lokal & Offline-First"),
    Latihan1("Latihan 1 • Preferensi", "Key-Value persisten di SQLDelight"),
    Latihan2("Latihan 2 • Repository", "CatatanRepository & Flow"),
    Latihan3("Latihan 3 • Offline Notes", "Tambah, Tampil & Hapus Catatan"),
    LaporanOffline("LaporKampus • Offline-first", "Daftar lokal, sinkronisasi, dan draf otomatis"),
}

@Composable
fun App(database: AppDatabase) {
    var screen by remember { mutableStateOf(Screen.Menu) }

    LaporKampusScreenShell(
        title = screen.title,
        subtitle = screen.subtitle,
        canNavigateBack = screen != Screen.Menu,
        onBack = { screen = Screen.Menu }
    ) {
        when (screen) {
            Screen.Menu -> LaporKampusMenuList(
                moduleTitle = "Pertemuan 7: Offline-First",
                moduleSubtitle = "Hezkiel Rajani Aritonang • 123140118\nPreferensi, draf, dan laporan lokal dengan SQLDelight.",
                items = listOf(
                    MenuItemData("HANDS-ON 1", "Preferensi Sederhana", "Hitung jumlah layar dibuka lintas restart", Icons.Default.Settings) { screen = Screen.Latihan1 },
                    MenuItemData("HANDS-ON 2", "SQLDelight Repository", "Query reaktif dengan asFlow & mapToList", Icons.Default.Build) { screen = Screen.Latihan2 },
                    MenuItemData("HANDS-ON 3", "Offline Notes UI", "CRUD catatan lokal dengan LazyColumn", Icons.AutoMirrored.Filled.List) { screen = Screen.Latihan3 },
                    MenuItemData("TUGAS", "LaporKampus Offline-first", "Database laporan dan draf otomatis", Icons.AutoMirrored.Filled.List) { screen = Screen.LaporanOffline },
                )
            )
            Screen.Latihan1 -> Handson1Screen(database)
            Screen.Latihan2 -> Handson2Screen(database)
            Screen.Latihan3 -> Handson3Screen(database)
            Screen.LaporanOffline -> LaporKampusOfflineScreen(database)
        }
    }
}
