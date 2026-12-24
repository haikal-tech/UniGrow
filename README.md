# 🌱 UniGrow - Aplikasi Panduan Pertanian Luar Talian

UniGrow adalah sebuah aplikasi mudah alih Android yang direka khusus untuk membantu petani baharu dan penggemar bercucuk tanam menguruskan penanaman sayur-sayuran di rumah secara mudah, bersistematik, dan **100% luar talian (*offline-first*)**.

---

## 🚀 Ciri-Ciri Utama

1. **100% Luar Talian (*Offline*)**:
   - Tiada sambungan internet diperlukan. Kesemua maklumat tanaman, tip keselamatan, dan panduan langkah demi langkah disimpan di dalam peranti.
2. **Pelbagai Jenis Tanaman**:
   - Panduan lengkap untuk tanaman seperti Terung 🍆, Tomato 🍅, Sawi 🥬, Cili 🌶️, dan Jagung 🌽.
3. **Panduan Bergambar & Terperinci**:
   - Setiap langkah penanaman dilengkapi dengan ilustrasi imej berkualiti tinggi dan tip berguna untuk memastikan tanaman tumbuh sihat.
4. **Sambung & Teruskan Langkah ▶️**:
   - Aplikasi ini menyimpan progres anda secara automatik. Apabila anda menekan butang **"Teruskan langkah ▶️"** di skrin utama, aplikasi akan terus membawa anda ke langkah terakhir anda berhenti (contohnya Langkah 4).
5. **Sejarah Penanaman Selesai**:
   - Selepas menyempurnakan kesemua langkah penanaman, aplikasi merekodkan pencapaian anda ke dalam menu sejarah pada skrin utama.
6. **Navigasi Mudah**:
   - Dilengkapi butang **Kembali**, **Seterusnya**, dan **Utama** pada setiap halaman panduan untuk pengalaman pengguna yang lancar.

---

## 📂 Struktur Projek & Seni Bina

* **`com.unigrow.app`**:
  * **`WelcomeActivity.java`**: Skrin aluan (*splash screen*) pembukaan aplikasi.
  * **`HomeActivity.java`**: Skrin utama dashboard (mula menanam, teruskan langkah, & sejarah).
  * **`ChooseActivity.java`**: Skrin pemilihan jenis tanaman.
  * **`GuideActivity.java`**: Skrin panduan langkah demi langkah interaktif dengan paparan imej.
  * **`DoneActivity.java`**: Skrin tahniah & penyimpanan rekod sejarah penanaman.
  * **`PlantData.java`**: Pangkalan data statik dalaman yang menyimpan semua data tanaman dan langkah.
  * **`ProgressStore.java`**: Pengurusan storan lokal menggunakan `SharedPreferences` untuk menyimpan progres dan sejarah.

---

## 🛠️ Keperluan Sistem & Cara Menjalankan

1. **Perisian**: Android Studio (versi terkini disyorkan dengan menyokong SDK 34 / Java 8).
2. **Cara Membuka**:
   - Muat turun atau salin folder projek ke dalam komputer anda.
   - Buka **Android Studio** > pilih **Open** > pilih folder projek `UniGrow`.
   - Biarkan Gradle menyegerakkan (*sync*) fail projek.
3. **Menjalankan Aplikasi**:
   - Sambungkan peranti fizikal Android atau buka pelancar Emulator (*AVD*).
   - Tekan butang **Run (▶)** di Android Studio.
