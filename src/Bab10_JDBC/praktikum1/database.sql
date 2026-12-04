CREATE
DATABASE IF NOT EXISTS db_akademik;
USE
db_akademik;

CREATE TABLE IF NOT EXISTS mahasiswa
(
    nim
    VARCHAR
(
    20
) PRIMARY KEY,
    nama VARCHAR
(
    100
) NOT NULL,
    prodi VARCHAR
(
    100
) NOT NULL,
    ipk DECIMAL
(
    3,
    2
) NOT NULL
    );

INSERT INTO mahasiswa (nim, nama, prodi, ipk)
VALUES ('231001', 'Siti Aminah', 'Informatika', 3.75) ON DUPLICATE KEY
UPDATE nama =
VALUES (nama);
