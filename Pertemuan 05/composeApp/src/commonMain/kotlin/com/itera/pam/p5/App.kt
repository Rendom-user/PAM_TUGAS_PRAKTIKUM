package com.itera.pam.p5

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itera.pam.p5.ui.LaporKampusTheme

private data class TabItem(val label: String, val route: Rute)
private val tabItems = listOf(TabItem("Daftar", Rute.Daftar), TabItem("Profil", Rute.Profil), TabItem("Bantuan", Rute.Bantuan))

@Composable
private fun AppContent() {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val showTabs = entry?.destination?.route?.contains("Daftar") == true ||
        entry?.destination?.route?.contains("Profil") == true || entry?.destination?.route?.contains("Bantuan") == true
    Scaffold(
        bottomBar = {
            if (showTabs) NavigationBar {
                tabItems.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination?.route?.contains(tab.route::class.simpleName ?: "") == true,
                        onClick = { nav.pindahTab(tab.route) },
                        icon = {}, label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(navController = nav, startDestination = Rute.Daftar, modifier = Modifier.padding(padding)) {
            composable<Rute.Daftar> { DaftarScreen(nav) }
            composable<Rute.Detail> { backStack ->
                val id = backStack.toRoute<Rute.Detail>().id
                val vm = remember(id) { DetailViewModel(id) }
                DetailScreen(vm, onBack = { nav.popBackStack() })
            }
            composable<Rute.Form> { FormScreen(onSelesai = { nav.navigate(Rute.Daftar) { popUpTo<Rute.Daftar> { inclusive = false }; launchSingleTop = true } }) }
            composable<Rute.Profil> { InfoScreen("Profil", "Hezkiel Rajani Aritonang", "NIM 123140118", editable = true) }
            composable<Rute.Bantuan> { InfoScreen("Pusat Bantuan", "LaporKampus", "Pilih laporan untuk melihat detail dan memperbarui status.") }
        }
    }
}

private fun NavHostController.pindahTab(route: Rute) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun DaftarScreen(nav: NavHostController) {
    val laporan by PenyimpananLaporan.laporan.collectAsState()
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("LaporKampus", style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        Text("Laporan fasilitas kampus")
        Button(onClick = { nav.navigate(Rute.Form) }) { Text("Buat laporan") }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(laporan, key = { it.id }) { item ->
                Card(onClick = { nav.navigate(Rute.Detail(item.id)) }, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("#${item.id} • ${item.judul}")
                        Text("${item.lokasi} • ${item.status}")
                    }
                }
            }
        }
    }
}

@Composable
private fun FormScreen(onSelesai: () -> Unit) {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var berhasil by remember { mutableStateOf(false) }
    LaunchedEffect(berhasil) {
        if (berhasil) onSelesai()
    }
    Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Buat Laporan", style = androidx.compose.material3.MaterialTheme.typography.headlineSmall)
        OutlinedTextField(judul, { judul = it }, label = { Text("Judul") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(lokasi, { lokasi = it }, label = { Text("Lokasi") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(deskripsi, { deskripsi = it }, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
        Button(enabled = judul.isNotBlank() && lokasi.isNotBlank(), onClick = {
            PenyimpananLaporan.tambah(judul, lokasi, deskripsi)
            berhasil = true
        }) { Text("Kirim laporan") }
    }
}

@Composable
private fun DetailScreen(vm: DetailViewModel, onBack: () -> Unit) {
    val state by vm.uiState.collectAsState()
    Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = onBack) { Text("Kembali") }
        when (val current = state) {
            DetailUiState.Memuat -> Text("Memuat laporan…")
            is DetailUiState.Gagal -> Text("Laporan tidak ditemukan\n${current.pesan}")
            is DetailUiState.Berhasil -> {
                Text(current.laporan.judul, style = androidx.compose.material3.MaterialTheme.typography.headlineSmall)
                Text("ID: ${current.laporan.id}")
                Text("Lokasi: ${current.laporan.lokasi}")
                Text(current.laporan.deskripsi)
                Text("Status: ${current.laporan.status}")
                Button(onClick = vm::ubahStatus) { Text("Ubah status") }
            }
        }
    }
}

@Composable
private fun InfoScreen(title: String, name: String, body: String, editable: Boolean = false) {
    var catatan by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        Text(name)
        Text(body)
        if (editable) {
            Text("Catatan profil (state tab)")
            OutlinedTextField(catatan, { catatan = it }, label = { Text("Tersimpan saat pindah tab") }, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun App() {
    LaporKampusTheme { AppContent() }
}
