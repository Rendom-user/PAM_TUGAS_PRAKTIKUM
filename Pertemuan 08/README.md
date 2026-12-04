# Pertemuan 8 — Fitur Khusus Platform

Proyek Kotlin Multiplatform Compose untuk **LaporKampus**, disesuaikan dengan identitas **Hezkiel Rajani Aritonang (123140118)**. Materi: `expect`/`actual`, interface dan implementasi palsu, izin runtime Android, serta foto bukti laporan.

## Cara menjalankan

Buka folder ini di Android Studio, tunggu Gradle sync, lalu jalankan konfigurasi `composeApp` pada emulator Android. Build APK juga dapat dilakukan dengan:

```powershell
.\gradlew.bat :composeApp:assembleDebug
```

Build Android berhasil pada 4 Desember 2026. Target iOS tersedia di source set, tetapi perlu macOS/Xcode untuk dibangun.

## Bagian 1 — Kebutuhan bersama, implementasi per platform

1. Uji sementara menambahkan `import android.content.Context` ke `commonMain/.../Platform.kt` menghasilkan:
   `Unresolved reference 'android'.`
   API Android tidak tersedia di `commonMain`; import sementara sudah dihapus.
2. Uji sementara menghapus `actual fun vibrate()` desktop, lalu menjalankan kompilasi desktop menghasilkan:
   `Expected vibrate has no actual declaration in module <composeApp> for JVM.`
   Deklarasi `actual` sudah dikembalikan. Implementasi tiap target harus melengkapi deklarasi `expect`.
3. Fitur platform yang dipilih: **getar dan kamera untuk bukti laporan**.

| Platform | Getar | Kamera dan izin |
|---|---|---|
| Android | `VibratorManager` (Android baru) atau `Vibrator` | Meminta izin `CAMERA` saat tombol ditekan dan membuka preview kamera |
| iOS | Haptic melalui `UIImpactFeedbackGenerator` | Contoh ini memakai placeholder; belum meminta izin kamera iOS |
| Desktop | No-op dengan pesan di console | Placeholder; tidak ada dialog izin kamera |

4. Kode bersama menyatakan kebutuhan melalui `expect`; setiap platform menyediakan `actual` sesuai API yang tersedia. Karena itu API khusus seperti `android.content.Context` harus tinggal di `androidMain`.

## Bagian 2 — Interface dan titik masuk platform

1. Untuk `gedungTerdekat`, contoh empat gedung berjarak 300 m, 150 m, 450 m, dan 80 m menghasilkan gedung keempat (80 m), karena jaraknya paling kecil. Prediksi dibuat sebelum menjalankan `minByOrNull { it.jarak }`.
2. `PemberitahuPalsu` mengimplementasikan interface `Pemberitahu` dan menambahkan setiap pesan ke `mutableListOf<String>()` (`pesanTerkirim`).
3. Interface fitur kelompok adalah `PenggetarPerangkat` dengan fungsi `getar()`. `PenggetarPalsu` menjadi implementasi uji dan mencatat berapa kali dipanggil (`jumlahGetar`).
4. Pola izin:

| Kondisi | Tindakan |
|---|---|
| Sebelum memakai fitur terlindungi | Periksa izin; jika belum ada, minta tepat saat pengguna memilih fitur |
| Izin ditolak | Jelaskan mengapa diperlukan dan sediakan kesempatan mencoba lagi |
| Desktop | Tidak menampilkan dialog Android; gunakan stub/placeholder |
| Versi palsu | Catat panggilan agar perilaku dapat diperiksa tanpa perangkat |

## Bagian 3 — Izin dan kamera

1. Manifest Android mendeklarasikan `android.permission.CAMERA`. `TombolFoto` berada di `androidMain`, meminta izin dengan `RequestPermission`, lalu membuka preview menggunakan `TakePicturePreview` jika diizinkan.
2. Tiga jalur sudah diuji dan direkam:
   - [Izin diberikan](records/izin-diberikan.mp4)
   - [Izin ditolak sekali](records/izin-ditolak-sekali.mp4)
   - [Izin ditolak dua kali](records/izin-ditolak-dua-kali.mp4)
3. Setelah penolakan berulang, tombol **Buka Pengaturan aplikasi** menjalankan `Settings.ACTION_APPLICATION_DETAILS_SETTINGS` untuk membuka halaman detail aplikasi.
4. Status izin direset dengan menghapus data aplikasi (`adb shell pm clear`) sebelum menguji jalur penolakan, setara dengan menghapus data atau memasang ulang aplikasi.

## Catatan implementasi

Tampilan dibuat sebagai variasi LaporKampus: menu memisahkan demo getar, foto bukti, dan fake interface. Nama dan NIM ditampilkan pada halaman utama. Implementasi kamera native aktif di Android; iOS dan desktop sengaja memberi placeholder untuk bagian kamera.
