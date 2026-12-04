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

INSERT INTO buku (kode, judul, penulis, tahun, stok)
VALUES ('B01', 'Pemrograman Java', 'Andi Wijaya', 2020, 5),
       ('B02', 'Basis Data', 'Budi Santoso', 2019, 3),
       ('B03', 'Pemrograman Berorientasi Objek', 'Dewi Lestari', 2022, 4) ON DUPLICATE KEY
UPDATE judul =
VALUES (judul);
