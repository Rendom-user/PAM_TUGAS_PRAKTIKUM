package com.itera.pam.p9

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "LaporKampus P9") { App() }
}

