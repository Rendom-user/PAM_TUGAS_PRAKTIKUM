package com.itera.pam.p10

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.Test
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {
    @Test fun tinjauBerhasilMenghasilkanStateSaran() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val vm = AsistenViewModel(AsistenPalsu())
            vm.tinjau("Lampu koridor padam")
            advanceUntilIdle()
            assertIs<AsistenUiState.Saran>(vm.uiState.value)
        } finally { Dispatchers.resetMain() }
    }

    @Test fun tinjauGagalMenghasilkanStateGagal() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val vm = AsistenViewModel(AsistenGagal())
            vm.tinjau("Lampu koridor padam")
            advanceUntilIdle()
            assertIs<AsistenUiState.Gagal>(vm.uiState.value)
        } finally { Dispatchers.resetMain() }
    }
}
