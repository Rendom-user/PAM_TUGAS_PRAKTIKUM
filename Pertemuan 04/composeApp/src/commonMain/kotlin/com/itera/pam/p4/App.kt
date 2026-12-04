package com.itera.pam.p4

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p4.latihan.Handson1Screen
import com.itera.pam.p4.latihan.Handson2Screen
import com.itera.pam.p4.latihan.Handson3Screen
import com.itera.pam.p4.ui.LaporKampusMenuList
import com.itera.pam.p4.ui.LaporKampusScreenShell
import com.itera.pam.p4.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P4", "State Management & MVVM"),
    Latihan1("Latihan 1 • Counter State", "remember & mutableStateOf"),
    Latihan2("Latihan 2 • State Hoisting", "Form Registrasi Pelapor"),
    Latihan3("Latihan 3 • Todo MVVM", "ViewModel & StateFlow"),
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
                moduleTitle = "Pertemuan 4: State & MVVM",
                moduleSubtitle = "Hezkiel Rajani Aritonang • 123140118\nState, state hoisting, dan ViewModel + StateFlow.",
                items = listOf(
                    MenuItemData("HANDS-ON 1", "Counter App dengan State", "Increment, decrement, dan reset state", Icons.Default.Build) { screen = Screen.Latihan1 },
                    MenuItemData("HANDS-ON 2", "Form dengan State Hoisting", "Stateless LabeledTextField & preview live", Icons.Default.Person) { screen = Screen.Latihan2 },
                    MenuItemData("HANDS-ON 3", "Todo App dengan ViewModel", "StateFlow, immutable state & LazyColumn", Icons.AutoMirrored.Filled.List) { screen = Screen.Latihan3 },
                )
            )
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Latihan3 -> Handson3Screen()
        }
    }
}
