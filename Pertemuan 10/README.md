# Pertemuan 10 — Pengujian dan Dependency Injection

Aplikasi P10 meneruskan tema LaporKampus dengan asisten saran. Implementasi menggunakan validasi input, `AsistenViewModel`, fake yang dapat sukses/gagal, pengujian Compose, dan Koin. Identitas aplikasi: Hezkiel Rajani Aritonang · 123140118.

## Isi hands-on

- `ValidasiLaporan.kt`: aturan `bisaKirim`, judul minimal tiga karakter setelah spasi dipangkas.
- `AsistenViewModel.kt`: state Kosong, Memuat, Saran, dan Gagal.
- `ModulAplikasi.kt`: `dataModule` menyediakan fake asisten dan `uiModule` menyediakan ViewModel; `App` memasang keduanya dengan `KoinApplication`, layar mengambilnya lewat `koinViewModel()`.
- `src/commonTest`: empat test validasi, tiga test fake asisten, dua test ViewModel, satu Compose UI test, dan satu test modul Koin yang memanggil `stopKoin()`.

## Jalankan test

Dari folder proyek, jalankan `./gradlew :composeApp:desktopTest`. Test berjalan di desktop; target iOS memerlukan host macOS.

## Jawaban singkat

1. Dependensi `kotlin.test`, `kotlinx-coroutines-test`, dan Compose UI test dipasang untuk `commonTest`; `desktopTest` berhasil.
2. Test `bisaKirim` menguji judul kosong, terlalu pendek, batas tiga karakter, dan spasi tepi. Jika validasi diganti `isNotEmpty`, kasus judul `AC` akan keliru lolos.
3. Perubahan mutasi tadi hanya eksperimen lokal; validasi final tetap mensyaratkan tiga karakter.
4. Tanpa `kotlin.test`, assertion harus ditulis sendiri; compiler tidak menyediakan anotasi `@Test` dan assertion lintas target.
5. Fake asisten sukses dan gagal dipilih melalui implementasi interface `AsistenLaporan`; respons error dikonfigurasi lewat `AsistenGagal`.
6. Dua test ViewModel memeriksa state Saran dan Gagal setelah coroutine diselesaikan.
7. Tiga test asisten memeriksa hasil fake, kegagalan, dan kelengkapan saran; test UI memeriksa form dan state awal.
8. Dependency injection memisahkan data dan UI. `ModulAplikasiTest` memuat modul, mengambil dependensi, lalu menghentikan Koin di `finally`.
9. Pada contoh `File.kt`, teks kosong bukan tinggi numerik yang valid; parsing ke angka harus gagal atau divalidasi sebelum dipakai agar tidak crash.

## Hasil verifikasi

`desktopTest`: 11 test lulus.


## Bukti desktopTest

Laporan Gradle lokal: composeApp/build/reports/tests/desktopTest/index.html. Hasil terakhir: 11 test, 0 gagal, 100% berhasil.


![Bukti desktopTest P10](screenshots/desktopTest-p10.png)

