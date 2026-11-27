# DigitalClock

Aplikasi jam digital Android native menggunakan Kotlin + XML Views.

## Fitur

- Jam 24 jam dengan detik (`HH:mm:ss`)
- Hari dan tanggal Bahasa Indonesia
- Persentase baterai dari Android
- Warna jam, tanggal, dan baterai bisa diatur terpisah
- Pengaturan disimpan menggunakan SharedPreferences
- Opsi menjaga layar tetap menyala
- Tampilan hitam fullscreen
- Build APK otomatis melalui GitHub Actions

## Versi toolchain

- Android Gradle Plugin: 9.3.1
- Kotlin Gradle Plugin: 2.4.21 (Kotlin bawaan AGP, dipin melalui buildscript)
- Gradle: 9.7.0
- JDK: 21
- compileSdk / targetSdk: 36
- minSdk: 23
- AppCompat: 1.8.0
- Activity: 1.13.0
- Core KTX: 1.19.1

Versi AGP dipasangkan dengan Kotlin 2.4.21 berdasarkan matriks kompatibilitas resmi Kotlin.
