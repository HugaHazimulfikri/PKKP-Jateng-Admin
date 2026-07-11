# PKKP-Jateng-Admin

Sistem Seleksi Administrasi Berkas & Input Penilaian Ujian Program Pendampingan Kontrak Kerja Pemuda (PKKP) Provinsi Jawa Tengah berbasis Desktop Java Swing dengan tampilan modern (School UI Dashboard Style).

## 🌟 Fitur Utama
* **UI/UX Modern & Premium**: Menggunakan FlatLaf Look and Feel dengan desain melengkung (rounded components) dan palet warna Navy modern.
* **Dual Theme Switcher**: Dukungan mode Gelap (Dark Mode) dan mode Terang (Light Mode) yang terintegrasi secara dinamis.
* **Auto DPI Scaling (HiDPI)**: Skala otomatis (min. 1.35x) agar tampilan tetap proporsional dan nyaman dibaca pada monitor beresolusi tinggi (Full HD / 4K) baik via IDE maupun JAR.
* **Vector Graphics Icons**: Semua ikon menu sidebar, tombol volume/lonceng, hamburger menu, dan logo dilukis secara manual via program `Graphics2D` (bebas dari isu font kotak-kotak).
* **Data Visualisasi**: Bar Chart interaktif dinamis yang menyesuaikan dengan tema aktif.
* **Database Utility**: Fitur backup & restore database langsung dari aplikasi.
* **Master & Transaksi Lengkap**: Kelola pendaftar, wilayah (kabupaten/kecamatan/kelurahan), seleksi administrasi, input nilai ujian, rekapitulasi laporan, dan manajemen hak akses petugas.

## 🛠️ Tech Stack
* **Bahasa**: Java (JDK 8 ke atas)
* **GUI Library**: Java Swing & Java AWT
* **Look and Feel**: FlatLaf (FlatLightLaf & FlatDarkLaf)
* **Database**: MySQL (Port 3306 / 3308)

## 🚀 Cara Menjalankan Proyek

### 1. Persiapan Database
1. Buka phpMyAdmin atau MySQL client Anda.
2. Buat database baru dengan nama `db_pkkp`.
3. Import file database **`db_pkkp.sql`** yang ada di direktori utama proyek ini ke dalam database tersebut.

### 2. Kompilasi & Build (Menghasilkan JAR)
Cukup klik dua kali file **`build_jar.bat`** di direktori utama proyek. Script ini akan otomatis:
* Membersihkan build lama.
* Mengompilasi seluruh kode Java dengan target kompatibilitas Java 8.
* Membuat folder output **`dist`** lengkap dengan file **`dist\ProyekAkhirPBO.jar`** beserta folder library pendukungnya.

### 3. Menjalankan Aplikasi
* **Double-click langsung**: Masuk ke folder `dist` dan klik dua kali file **`ProyekAkhirPBO.jar`**.
* **Melalui Batch Script**: Klik dua kali file **`run.bat`** di direktori utama.
* **Melalui Command Line**:
  ```cmd
  java -jar dist\ProyekAkhirPBO.jar
  ```
