CREATE
DATABASE IF NOT EXISTS db_perpustakaan;
USE
db_perpustakaan;

CREATE TABLE IF NOT EXISTS buku
(
    kode
    VARCHAR
(
    10
) PRIMARY KEY,
    judul VARCHAR
(
    100
) NOT NULL,
    penulis VARCHAR
(
    50
) NOT NULL,
    tahun INT NOT NULL,
    stok INT NOT NULL
    );

CREATE TABLE IF NOT EXISTS petugas
(
    id
    INT
    AUTO_INCREMENT
    PRIMARY
    KEY,
    username
    VARCHAR
(
    30
) NOT NULL UNIQUE,
    password VARCHAR
(
    64
) NOT NULL,
    nama_lengkap VARCHAR
(
    50
) NOT NULL,
    peran VARCHAR
(
    10
) NOT NULL
    );

INSERT INTO buku (kode, judul, penulis, tahun, stok)
VALUES ('B01', 'Pemrograman Java', 'Andi Wijaya', 2020, 5),
       ('B02', 'Basis Data', 'Budi Santoso', 2019, 3),
       ('B03', 'Pemrograman Berorientasi Objek', 'Dewi Lestari', 2022, 4) ON DUPLICATE KEY
UPDATE judul =
VALUES (judul);

INSERT INTO petugas (username, password, nama_lengkap, peran)
VALUES ('admin', SHA2('admin123', 256), 'Administrator', 'admin'),
       ('petugas1', SHA2('petugas123', 256), 'Petugas Satu', 'petugas'),
       ('petugas2', SHA2('petugas456', 256), 'Petugas Dua', 'petugas') ON DUPLICATE KEY
UPDATE nama_lengkap =
VALUES (nama_lengkap);
