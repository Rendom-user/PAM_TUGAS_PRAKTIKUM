package com.itera.pam.p5

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

 data class Laporan(val id: Int, val judul: String, val lokasi: String, val deskripsi: String, val status: String)

object PenyimpananLaporan {
    private val _laporan = MutableStateFlow(
        listOf(
            Laporan(7, "Lampu koridor mati", "Gedung C", "Lampu di lantai dua tidak menyala sejak kemarin.", "Menunggu"),
            Laporan(8, "Keran bocor", "Toilet perpustakaan", "Keran wastafel terus menetes.", "Diproses"),
            Laporan(9, "Kursi rusak", "Ruang kuliah B-204", "Satu kursi di baris belakang perlu diperbaiki.", "Selesai")
        )
    )
    val laporan: StateFlow<List<Laporan>> = _laporan.asStateFlow()
    fun tambah(judul: String, lokasi: String, deskripsi: String) {
        val id = (_laporan.value.maxOfOrNull { it.id } ?: 0) + 1
        _laporan.value = listOf(Laporan(id, judul, lokasi, deskripsi, "Menunggu")) + _laporan.value
    }
    fun ubahStatus(id: Int) {
        _laporan.value = _laporan.value.map { if (it.id == id) it.copy(status = if (it.status == "Selesai") "Diproses" else "Selesai") else it }
    }
}

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Berhasil(val laporan: Laporan) : DetailUiState
    data class Gagal(val pesan: String) : DetailUiState
}

class DetailViewModel(private val id: Int) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()
    init {
        viewModelScope.launch {
            PenyimpananLaporan.laporan.collect { daftar ->
                val item = daftar.find { it.id == id }
                _uiState.value = if (item == null) DetailUiState.Gagal("Laporan dengan ID $id tidak ditemukan.")
                else DetailUiState.Berhasil(item)
            }
        }
    }
    fun ubahStatus() = PenyimpananLaporan.ubahStatus(id)
}
