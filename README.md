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

Versi AGP dipasangkan dengan Kotlin 2.4.21 berdasarkan matriks kompatibilitas resmi Kotlin. Jangan menaikkan AGP atau Gradle secara terpisah tanpa memeriksa matriks kompatibilitas.

## Cara upload ke GitHub
1. Buat repository kosong bernama `DigitalClock` di https://github.com/new
2. Ekstrak ZIP ini.
3. Buka Git Bash di folder `DigitalClock`.
4. Jalankan:

```bash
git init
git branch -M main
git add .
git commit -m "Initial commit - DigitalClock"
git remote add origin https://github.com/USERNAME/DigitalClock.git
git push -u origin main
```

Ganti `USERNAME` dengan username GitHub kamu.

## Cara mendapatkan APK
1. Buka repository GitHub.
2. Pilih tab **Actions**.
3. Buka workflow **Build DigitalClock APK**.
4. Tunggu sampai status berwarna hijau.
5. Buka hasil workflow, lalu bagian **Artifacts**.
6. Download `DigitalClock-debug-apk.zip`.
7. Ekstrak ZIP dan install `app-debug.apk` di HP Android.

Jika workflow tidak berjalan, buka tab Actions dan izinkan Actions untuk repository tersebut melalui Settings > Actions > General.

## Build lokal (opsional)
Jika Gradle 9.7.0, JDK 21, dan Android SDK 36 sudah tersedia:

```bash
gradle assembleDebug
```

APK akan berada di:

`app/build/outputs/apk/debug/app-debug.apk`

## Catatan
- `FLAG_KEEP_SCREEN_ON` hanya berlaku ketika Activity tampil di foreground.
- Aplikasi tidak meminta izin baterai atau menjalankan service di latar belakang.
- Untuk menjaga layar tetap menyala, aktifkan switch **Layar tetap menyala** dari sidebar.
- Penggunaan layar terus-menerus dapat menguras baterai dan berisiko menimbulkan burn-in pada panel OLED.
