# Pertemuan 07 — Penyimpanan Lokal dan Offline-First

Nama: Hezkiel Rajani Aritonang  
NIM: 123140118

Latihan Compose Multiplatform bertema LaporKampus, diadaptasi dari contoh praktikum pertemuan 7.

- Preferensi key-value menggunakan tabel SQLDelight.
- Repository catatan dengan query reaktif menggunakan Flow.
- Menambahkan, menampilkan, dan menghapus catatan lokal tanpa koneksi internet.

## Screenshot

![Tampilan utama Pertemuan 07 di Android](screenshot.png)

Buka folder ini di Android Studio, lakukan Gradle sync, lalu jalankan `composeApp` pada Android. SQLDelight menghasilkan kelas database saat build. Driver Android menyimpan data di perangkat; driver desktop contoh menggunakan database dalam memori sehingga datanya tidak bertahan setelah aplikasi ditutup. Latihan preferensi menggunakan SQLDelight, bukan DataStore.
