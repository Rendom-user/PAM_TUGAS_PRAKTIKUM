package com.itera.pam.p5

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p5.latihan.Handson1Screen
import com.itera.pam.p5.latihan.Handson2Screen
import com.itera.pam.p5.latihan.Handson3Screen
import com.itera.pam.p5.ui.LaporKampusMenuList
import com.itera.pam.p5.ui.LaporKampusScreenShell
import com.itera.pam.p5.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P5", "Navigasi Antar Layar"),
    Latihan1("Latihan 1 • NavHost Dasar", "Pindah Home <-> Detail"),
    Latihan2("Latihan 2 • Passing Data", "Kirim argumen route itemId"),
    Latihan3("Latihan 3 • Bottom Nav", "NavigationBar & saveState"),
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
                moduleTitle = "Pertemuan 5: Navigasi Layar",
                moduleSubtitle = "Hezkiel Rajani Aritonang • 123140118\nNavigasi layar, pengiriman data, dan bottom navigation.",
                items = listOf(
                    MenuItemData("HANDS-ON 1", "NavHost & NavController Dasar", "Berpindah antar rute Home dan Detail", Icons.Default.Home) { screen = Screen.Latihan1 },
                    MenuItemData("HANDS-ON 2", "Passing Data via Arguments", "Mengirim itemId melalui route parameter", Icons.AutoMirrored.Filled.Send) { screen = Screen.Latihan2 },
                    MenuItemData("HANDS-ON 3", "Bottom Navigation Bar", "3 tab dengan popUpTo, launchSingleTop & restoreState", Icons.Default.Menu) { screen = Screen.Latihan3 },
                )
            )
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Latihan3 -> Handson3Screen()
        }
    }
}
