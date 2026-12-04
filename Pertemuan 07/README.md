# Pertemuan 07 — Penyimpanan Lokal dan Offline-first

**Nama:** Hezkiel Rajani Aritonang  
**NIM:** 123140118

## Bagian 1 — Menyimpan data di perangkat

1. Demo masalah: sebelum ada penyimpanan lokal, mode pesawat membuat request gagal dan daftar tidak tersedia setelah aplikasi dibuka ulang. Draf yang hanya berada di state layar juga hilang ketika layar dibuat ulang.
2. Preferensi ringan disimpan sebagai key-value; laporan dan draf di database; foto bukti sebagai berkas dengan path di database; pilihan filter/urutan di preferensi.
3. SQLDelight sudah terpasang. Task `:composeApp:generateCommonMainAppDatabaseInterface` berhasil dijalankan.
4. Catatan DataStore KMP: buat Preferences DataStore menggunakan `DataStoreFactory` di kode bersama. Android membuat storage di `Context.filesDir`, iOS menggunakan `NSDocumentDirectory`, dan desktop menentukan path file sendiri. Preferences DataStore didukung untuk KMP.

## Bagian 2 — SQLDelight

1. `Laporan.sq` memiliki query `semua`, `byId`, `simpan`, `hapusSemua`, dan `hapusById`. `Draf.sq` menyediakan query baca, simpan, dan hapus draf.
2. Kelas hasil generate menunjukkan `id` bertipe `Long`; `judul`, `lokasi`, `deskripsi`, dan `status` bertipe `String`.
3. `DatabaseDriverFactory` menggunakan `AndroidSqliteDriver` di Android, `NativeSqliteDriver` di iOS, dan `JdbcSqliteDriver` di desktop.
4. Tombol uji memanggil `simpan` dua kali dengan ID 900001 dan 900002, lalu membaca `semua().executeAsList()`. Hasilnya tercetak di Logcat sebagai dua objek `Laporan`, kemudian kedua baris uji dihapus kembali.

## Bagian 3 — Offline-first dan draf otomatis

1. `SumberLaporanOffline.pantauSemua()` mengamati query SQLDelight sebagai `Flow<List<Laporan>>`. `segarkan()` mengambil data dari API lalu menyimpan hasilnya ke database lokal.
2. Uji emulator: setelah 100 laporan tersimpan, mode pesawat diaktifkan, aplikasi di-force-stop dan dibuka ulang. Sesudah layar LaporKampus dibuka, 100 laporan lokal tetap muncul. Pesan jaringan yang terlihat: `Unable to resolve host "jsonplaceholder.typicode.com": No address associated with hostname`. Daftar lokal tetap tersedia.
3. Form menyimpan judul, lokasi, dan deskripsi ke tabel `Draf` otomatis. Nilai `Draf uji`, `Gedung test`, dan `Lampu-mati-lantai-dua` berhasil pulih setelah aplikasi dibuka ulang dalam mode pesawat. Jika kirim gagal, form dan draf tetap ada; form dikosongkan hanya jika hasilnya `Laporan terkirim`.
4. Urutan akhir adalah membaca/mengamati database lokal terlebih dahulu, lalu menyegarkan jaringan. Jika urutan dibalik sehingga layar menunggu jaringan sebelum membaca cache, tampilan awal bergantung pada respons jaringan dan dapat tertahan saat offline. Kode dikembalikan ke pola lokal-dulu.

## Commit

[Commit implementasi 5fe8dfb](https://github.com/Rendom-user/PAM_TUGAS_PRAKTIKUM/commit/5fe8dfb) — menambahkan SQLDelight Laporan/Draf, repository offline-first, sinkronisasi Ktor, serta autosave draf.

## Screenshot emulator

![Daftar dan draf LaporKampus tetap tersedia tanpa jaringan](screenshot.png)

## Build dan generator

```powershell
.\gradlew.bat :composeApp:generateCommonMainAppDatabaseInterface --gradle-user-home D:\Gradle
.\gradlew.bat :composeApp:assembleDebug --gradle-user-home D:\Gradle
```
