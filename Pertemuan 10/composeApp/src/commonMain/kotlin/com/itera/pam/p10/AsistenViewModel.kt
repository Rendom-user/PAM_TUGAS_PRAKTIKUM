package com.itera.pam.p10

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val hasil: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenViewModel(private val asisten: AsistenLaporan) : ViewModel() {
    private val _uiState = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val uiState: StateFlow<AsistenUiState> = _uiState.asStateFlow()

    fun tinjau(deskripsi: String, sumber: AsistenLaporan = asisten) {
        viewModelScope.launch {
            _uiState.value = AsistenUiState.Memuat
            _uiState.value = sumber.beriSaran(deskripsi).fold(
                { AsistenUiState.Saran(it) },
                { AsistenUiState.Gagal(it.message ?: "Terjadi kesalahan.") },
            )
        }
    }
}
