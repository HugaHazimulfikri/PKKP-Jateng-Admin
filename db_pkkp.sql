-- Hapus database lama jika ada
DROP DATABASE IF EXISTS db_pkkp;

-- Buat database baru
CREATE DATABASE db_pkkp;
USE db_pkkp;

-- 1. Tabel Users
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    nama VARCHAR(100) NOT NULL,
    role ENUM('admin', 'petugas') NOT NULL DEFAULT 'petugas'
);

-- 2. Tabel Kabupaten / Kota
CREATE TABLE kabupaten_kota (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_kabupaten VARCHAR(100) NOT NULL UNIQUE
);

-- 3. Tabel Kecamatan
CREATE TABLE kecamatan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_kabupaten INT NOT NULL,
    nama_kecamatan VARCHAR(100) NOT NULL,
    FOREIGN KEY (id_kabupaten) REFERENCES kabupaten_kota(id) ON DELETE CASCADE,
    UNIQUE KEY uq_kecamatan (id_kabupaten, nama_kecamatan)
);

-- 4. Tabel Kelurahan / Desa
CREATE TABLE kelurahan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_kecamatan INT NOT NULL,
    nama_kelurahan VARCHAR(100) NOT NULL,
    FOREIGN KEY (id_kecamatan) REFERENCES kecamatan(id) ON DELETE CASCADE,
    UNIQUE KEY uq_kelurahan (id_kecamatan, nama_kelurahan)
);

-- 5. Tabel Peserta
CREATE TABLE peserta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nik VARCHAR(16) NOT NULL UNIQUE,
    nama VARCHAR(100) NOT NULL,
    jenis_kelamin ENUM('Laki-laki', 'Perempuan') NOT NULL,
    telepon VARCHAR(15) NOT NULL,
    alamat TEXT NOT NULL,
    id_kabupaten INT NOT NULL,
    id_kecamatan INT NOT NULL,
    id_kelurahan INT NOT NULL,
    pendidikan_terakhir VARCHAR(50) NOT NULL,
    status_seleksi ENUM('Pending', 'Lolos Administrasi', 'Tidak Lolos Administrasi', 'Lolos Seleksi Akhir', 'Tidak Lolos Seleksi Akhir') DEFAULT 'Pending',
    FOREIGN KEY (id_kabupaten) REFERENCES kabupaten_kota(id),
    FOREIGN KEY (id_kecamatan) REFERENCES kecamatan(id),
    FOREIGN KEY (id_kelurahan) REFERENCES kelurahan(id)
);

-- 6. Tabel Seleksi Administrasi
CREATE TABLE seleksi_administrasi (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_peserta INT NOT NULL UNIQUE,
    status_berkas ENUM('Lengkap', 'Tidak Lengkap') NOT NULL,
    keterangan TEXT,
    tanggal_seleksi DATE NOT NULL,
    FOREIGN KEY (id_peserta) REFERENCES peserta(id) ON DELETE CASCADE
);

-- 7. Tabel Penilaian
CREATE TABLE penilaian (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_peserta INT NOT NULL UNIQUE,
    nilai_tertulis DOUBLE NOT NULL,
    nilai_wawancara DOUBLE NOT NULL,
    nilai_akhir DOUBLE NOT NULL,
    tanggal_penilaian DATE NOT NULL,
    FOREIGN KEY (id_peserta) REFERENCES peserta(id) ON DELETE CASCADE
);

-- DATA AWAL (SEED DATA)
-- Users
INSERT INTO users (username, password, nama, role) VALUES 
('admin', 'admin123', 'Super Admin PKKP', 'admin'),
('petugas', 'petugas123', 'Petugas Lapangan', 'petugas');

-- Kabupaten/Kota
INSERT INTO kabupaten_kota (nama_kabupaten) VALUES 
('Kota Semarang'),
('Kabupaten Demak'),
('Kabupaten Kendal');

-- Kecamatan
-- Semarang (ID: 1)
INSERT INTO kecamatan (id_kabupaten, nama_kecamatan) VALUES 
(1, 'Semarang Tengah'),
(1, 'Semarang Barat');
-- Demak (ID: 2)
INSERT INTO kecamatan (id_kabupaten, nama_kecamatan) VALUES 
(2, 'Sayung');
-- Kendal (ID: 3)
INSERT INTO kecamatan (id_kabupaten, nama_kecamatan) VALUES 
(3, 'Kaliwungu');

-- Kelurahan
-- Semarang Tengah (ID: 1)
INSERT INTO kelurahan (id_kecamatan, nama_kelurahan) VALUES 
(1, 'Pendrikan Kidul'),
(1, 'Sekayu');
-- Semarang Barat (ID: 2)
INSERT INTO kelurahan (id_kecamatan, nama_kelurahan) VALUES 
(2, 'Krobokan');
-- Sayung (ID: 3)
INSERT INTO kelurahan (id_kecamatan, nama_kelurahan) VALUES 
(3, 'Purwosari');
-- Kaliwungu (ID: 4)
INSERT INTO kelurahan (id_kecamatan, nama_kelurahan) VALUES 
(4, 'Kutoharjo');

-- Contoh Data Peserta awal
INSERT INTO peserta (nik, nama, jenis_kelamin, telepon, alamat, id_kabupaten, id_kecamatan, id_kelurahan, pendidikan_terakhir, status_seleksi) VALUES
('3374012345678901', 'Budi Santoso', 'Laki-laki', '08123456789', 'Jl. Nakula Raya No. 5', 1, 1, 1, 'S1 Teknik Informatika', 'Pending'),
('3374019876543210', 'Siti Aminah', 'Perempuan', '08987654321', 'Jl. Pemuda No. 12', 1, 1, 2, 'S1 Akuntansi', 'Pending'),
('3321011112222333', 'Joko Susilo', 'Laki-laki', '08566778899', 'Desa Purwosari RT 02/RW 01', 2, 3, 4, 'D3 Manajemen', 'Pending');
