package com.itera.pam.p8.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p8.PemberitahuPalsu

@Composable
fun Handson3Screen() {
    val pemberitahu = PemberitahuPalsu()
    Column(Modifier.padding(16.dp)) {
        Text("Versi palsu untuk menguji fitur platform tanpa membuka dialog Android.")
        Button(onClick = { pemberitahu.tampilkan("Laporan uji Hezkiel") }) { Text("Catat pesan") }
        Text("Pesan tersimpan: ${pemberitahu.pesanTerkirim.joinToString()}")
    }
}
