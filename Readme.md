# Aplikasi Perpustakaan (Java - NetBeans)

## Deskripsi

Aplikasi Perpustakaan adalah aplikasi berbasis Java yang digunakan untuk mengelola data buku, peminjaman, dan pengembalian buku. Aplikasi ini dibuat untuk membantu pengelolaan sistem perpustakaan secara sederhana.

## Fitur

* Manajemen data buku (tambah, ubah, hapus)
* Proses peminjaman buku
* Proses pengembalian buku
* Admin dapat melihat data peminjam buku
* Penyimpanan data menggunakan database MySQL

## Teknologi

* Java
* NetBeans
* MySQL
* JDBC (MySQL Connector)

## Struktur Folder

* `src/` : Source code aplikasi
* `database/` : Berisi file database
* `database/bukiin.sql` : File database utama
* `mysql-connector-j-9.3.0.jar` : Driver koneksi MySQL

## Cara Menjalankan

1. Clone repository ini
2. Import file `database/bukiin.sql` ke MySQL
3. Buka project di NetBeans
4. Tambahkan library `mysql-connector-j-9.3.0.jar` ke project
5. Jalankan aplikasi

## Konfigurasi Database

Sesuaikan koneksi database pada kode program:

* Host: localhost
* User: root
* Password: sesuai pengaturan MySQL
* Database: bukiin

## Catatan

Pastikan MySQL sudah aktif dan library JDBC sudah terhubung dengan benar.

## Author

* Elya
