# NavBridge (Redmi Watch 6 Active Companion Bridge)

Aplikasi pendamping Android untuk meneruskan instruksi arah **Google Maps** ke **Mi Fitness** agar terbaca rapi di layar **Xiaomi Redmi Watch 6 Active**.

## Isi Paket Proyek
- `.github/workflows/build-apk.yml` — *Workflow* otomatis GitHub Actions untuk membangun `app-debug.apk`.
- `gradle.properties`, `settings.gradle.kts`, `build.gradle.kts`, `app/build.gradle.kts` — Konfigurasi Gradle & Kotlin Android.
- `app/src/main/AndroidManifest.xml` — Deklarasi `NotificationListenerService` dan izin notifikasi.
- `app/src/main/java/com/lutfy/navbridge/MapsNotificationListener.kt` — Penyaring & pemformat teks notifikasi navigasi Google Maps.
- `app/src/main/java/com/lutfy/navbridge/MainActivity.kt` — Pengaturan izin dan tombol uji coba notifikasi ke jam.

## Cara Build APK lewat GitHub
1. Ekstrak file ZIP ini, lalu *upload* seluruh isi foldernya ke repositori GitHub (branch `main`).
2. Masuk ke tab **Actions** di repositori GitHub, tunggu *workflow* **Build Debug APK** selesai (centang hijau).
3. Unduh *artifact* **NavBridge-debug-apk**, ekstrak file `.zip`-nya, lalu instal `app-debug.apk` di HP Android.
4. Aktifkan **Izinkan setelan terbatas** (Android 13+), beri izin **Akses Notifikasi**, centang **NavBridge** di **Mi Fitness**, dan kunci aplikasi di latar belakang.
