# Vivo Y17 Turbo Boost — project awal

Ini adalah kerangka project Android baru berdasarkan versi plugin yang ada di file `build.gradle` yang dikirim.

## Build APK lewat GitHub

1. Buat repository GitHub baru.
2. Upload seluruh isi folder ZIP ini ke branch `main` (jangan upload ZIP sebagai satu file).
3. Buka tab **Actions**.
4. Pilih workflow **Build Android APK**, lalu tekan **Run workflow**.
5. Setelah selesai, buka hasil run dan unduh artifact `VivoY17TurboBoost-debug-apk`.
6. Ekstrak artifact ZIP, lalu pasang `app-debug.apk` di perangkat.

## Persyaratan

- JDK 17
- Gradle 8.7
- Android Gradle Plugin 8.6.1
- Kotlin Android plugin 2.0.20
- Minimum Android API 28 (Android 9)

## Catatan penting

Aplikasi ini baru kerangka awal yang menampilkan halaman informasi. Ini bukan aplikasi pengoptimal sistem sungguhan dan tidak mengubah CPU, RAM, suhu, jaringan, atau performa perangkat. File project asli selain `build.gradle` belum diterima, jadi fitur aplikasi lama tidak dapat dipulihkan dari satu file tersebut.
