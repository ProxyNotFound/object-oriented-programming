# Bab 10 - JDBC

1. Jalankan `praktikum1/database.sql` di MySQL/XAMPP untuk praktikum JDBC, atau `tugas/database.sql` untuk aplikasi data
   buku.
2. Tambahkan MySQL Connector/J ke classpath project agar aplikasi Java dapat memuat driver JDBC.
3. Praktikum 1-6 memakai `db_akademik`. Koneksi bawaannya memakai username `root` dan password kosong; atur
   `PBO_DB_URL`, `PBO_DB_USER`, dan `PBO_DB_PASSWORD` sebagai environment variable jika konfigurasi MySQL berbeda.
4. Aplikasi tugas memakai `db_perpustakaan` melalui `Bab10_JDBC.tugas.Koneksi`.
5. Jalankan demo dari folder praktikum yang sedang dikerjakan. `praktikum3` sampai `praktikum6` memakai tabel
   `mahasiswa`.

Praktikum 1 menyiapkan database, praktikum 2 menguji koneksi, praktikum 3 membaca data, praktikum 4 menambah data,
praktikum 5 mengubah/menghapus data, dan praktikum 6 mencari data. `tugas/DemoPerpustakaan` menjalankan aplikasi Swing
CRUD data buku.
