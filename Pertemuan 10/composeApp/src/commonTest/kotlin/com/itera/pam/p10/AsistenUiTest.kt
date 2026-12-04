package com.itera.pam.p10

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import kotlin.test.Test

class AsistenUiTest {
    @OptIn(ExperimentalTestApi::class)
    @Test fun layarAwalMenampilkanFormDanKeadaanKosong() = runComposeUiTest {
        setContent {
            val owner = remember { object : ViewModelStoreOwner { override val viewModelStore = ViewModelStore() } }
            CompositionLocalProvider(LocalViewModelStoreOwner provides owner) { App() }
        }
        onNodeWithText("Asisten laporan").assertIsDisplayed()
        onNodeWithText("Belum ada saran").assertIsDisplayed()
        onNodeWithText("Tinjau laporan").assertIsDisplayed()
    }
}
