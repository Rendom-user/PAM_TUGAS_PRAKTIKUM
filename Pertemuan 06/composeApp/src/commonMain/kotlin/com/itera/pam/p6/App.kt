package com.itera.pam.p6

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p6.latihan.Handson1Screen
import com.itera.pam.p6.latihan.Handson2Screen
import com.itera.pam.p6.latihan.Handson3Screen
import com.itera.pam.p6.ui.LaporKampusMenuList
import com.itera.pam.p6.ui.LaporKampusScreenShell
import com.itera.pam.p6.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P6", "Networking REST API dengan Ktor"),
    Latihan1("Latihan 1 • Ktor Client", "HttpClient & JSON Serialization"),
    Latihan2("Latihan 2 • Repository", "State Loading / Success / Error"),
    Latihan3("Latihan 3 • Daftar User", "UI Loading, Error & Retry"),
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
                moduleTitle = "Pertemuan 6: Networking Ktor",
                moduleSubtitle = "Hezkiel Rajani Aritonang • 123140118\nREST API, repository, dan penanganan status data.",
                items = listOf(
                    MenuItemData("HANDS-ON 1", "Ktor Client Dasar & GET", "Konfigurasi ContentNegotiation & JSON", Icons.Default.Info) { screen = Screen.Latihan1 },
                    MenuItemData("HANDS-ON 2", "Repository & UiState", "State holder Loading, Success & Error", Icons.Default.Build) { screen = Screen.Latihan2 },
                    MenuItemData("HANDS-ON 3", "Tampilkan Data REST API", "LazyColumn, indikator loading & tombol retry", Icons.AutoMirrored.Filled.List) { screen = Screen.Latihan3 },
                )
            )
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Latihan3 -> Handson3Screen()
        }
    }
}
