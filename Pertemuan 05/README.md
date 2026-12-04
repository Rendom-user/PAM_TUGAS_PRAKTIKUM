# Pertemuan 05 — Navigasi dan Back Stack

**Nama:** Hezkiel Rajani Aritonang  
**NIM:** 123140118

Implementasi LaporKampus untuk praktikum Navigation Compose: rute bertipe, pengiriman ID laporan, form, bottom navigation, dan state detail berbasis `StateFlow`.

## Bagian 1 — NavHost dan rute

- **1.** Menambahkan Navigation Compose dan plugin Kotlin Serialization di version catalog serta Gradle.
- **2.** `Rute.kt` mendefinisikan lima rute serializable: `Daftar`, `Detail(id)`, `Form`, `Profil`, dan `Bantuan`. `App.kt` memakai `NavHost` dan rute bertipe, menggantikan `when` yang sebelumnya mengatur layar.
- **3.** Diuji pada emulator Android: membuka daftar, memilih laporan ID 7, lalu menekan Back sistem. Aplikasi kembali ke daftar.
- **4.** Saat `@Serializable` pada rute Detail dilepas sementara, build masih lolos tetapi aplikasi force-close ketika dibuka dan Android menampilkan **Application Error: com.itera.pam.p5**. Anotasi dikembalikan sebelum build final.

## Bagian 2 — Back stack dan menu bawah

- **1.** Form memakai `LaunchedEffect(berhasil)` untuk menavigasi ke daftar sesudah laporan berhasil ditambahkan.
- **2–3.** Percobaan urutan Daftar → Profil → Bantuan: dengan `navigate()` biasa, perlu **2 kali Back** untuk kembali ke Daftar. Dengan `pindahTab` (pop ke start destination, `saveState`, `launchSingleTop`, `restoreState`), perlu **1 kali Back** untuk kembali ke Daftar. Back berikutnya keluar dari alur aplikasi.
- **4.** Kolom catatan Profil memakai `rememberSaveable`. Dengan `restoreState = true`, isi catatan kembali saat tab Profil dibuka lagi. Jika `restoreState` dihapus, entry tab baru tidak memulihkan isi catatan yang tersimpan.

## Bagian 3 — Detail memuat sendiri

- **1.** `DetailUiState` memiliki keadaan `Memuat`, `Berhasil`, dan `Gagal`. `DetailViewModel` mengamati `PenyimpananLaporan.laporan` melalui `StateFlow`.
- **2.** Layar Detail menampilkan ketiga keadaan tersebut. ID yang tidak ada menghasilkan pesan “Laporan dengan ID … tidak ditemukan.”
- **3.** Tombol **Ubah status** memperbarui penyimpanan bersama. Perubahan status laporan ID 7 terlihat di layar daftar setelah kembali.
- **4.** Pada rute string dengan argumen `IntType`, `detail/abc` gagal diparse karena `abc` bukan bilangan bulat (umumnya `IllegalArgumentException` berisi `For input string: "abc"`). Implementasi akhir memakai rute bertipe agar argumen ID tidak dibentuk sebagai string manual.

## Tautan commit

Commit implementasi seluruh tiga bagian: [1dcec37](https://github.com/Rendom-user/PAM_TUGAS_PRAKTIKUM/commit/1dcec37) — implementasi kode untuk Bagian 1–3..

## Screenshot emulator

![Daftar laporan LaporKampus pada emulator Android](screenshot.png)

## Build

Build Android berhasil dengan JDK 21, Android SDK `D:\Android\Sdk`, dan Gradle user home `D:\Gradle`:

```powershell
.\gradlew.bat :composeApp:assembleDebug --gradle-user-home D:\Gradle
```
