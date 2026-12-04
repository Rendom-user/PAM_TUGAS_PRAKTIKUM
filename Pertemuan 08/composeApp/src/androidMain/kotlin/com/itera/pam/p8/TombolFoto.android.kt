package com.itera.pam.p8

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
actual fun TombolFoto() {
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }
    var jumlahPermintaan by rememberSaveable { mutableStateOf(0) }
    var status by rememberSaveable { mutableStateOf("Tekan tombol untuk meminta izin kamera.") }
    var foto by remember { mutableStateOf<android.graphics.Bitmap?>(null) }

    val kamera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        foto = bitmap
        status = if (bitmap == null) "Kamera ditutup tanpa mengambil foto." else "Foto bukti berhasil diambil."
    }
    val izin = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { diizinkan ->
        if (diizinkan) {
            status = "Izin kamera diberikan."
            kamera.launch(null)
        } else {
            val perluPenjelasan = activity?.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) == true
            status = when {
                perluPenjelasan -> "Izin ditolak sekali. Kamu masih bisa mencoba lagi."
                jumlahPermintaan >= 2 -> "Izin ditolak dua kali. Aktifkan kamera lewat Pengaturan aplikasi."
                else -> "Izin ditolak. Coba lagi atau buka Pengaturan jika dialog tidak muncul."
            }
        }
    }
    val bukaPengaturan = jumlahPermintaan >= 2 && !hasCameraPermission() &&
        activity?.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) != true

    Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        Button(onClick = {
            if (hasCameraPermission()) kamera.launch(null)
            else {
                jumlahPermintaan++
                izin.launch(Manifest.permission.CAMERA)
            }
        }) { Text(if (hasCameraPermission()) "Ambil foto bukti" else "Minta izin & buka kamera") }
        Text(status)
        foto?.let { Image(it.asImageBitmap(), contentDescription = "Foto bukti laporan", modifier = Modifier.fillMaxWidth()) }
        if (!hasCameraPermission() && jumlahPermintaan == 1) {
            Button(onClick = {
                jumlahPermintaan++
                izin.launch(Manifest.permission.CAMERA)
            }) { Text("Coba minta izin lagi") }
        }
        if (bukaPengaturan) {
            Button(onClick = {
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null))
                context.startActivity(intent)
            }) { Text("Buka Pengaturan aplikasi") }
        }
    }
}
