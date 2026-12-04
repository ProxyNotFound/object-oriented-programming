USE
db_akademik;

CREATE TABLE IF NOT EXISTS pengguna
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

INSERT INTO pengguna (username, password, nama_lengkap, peran)
VALUES ('admin', SHA2('admin123', 256), 'Administrator', 'admin'),
       ('bintang', SHA2('bintang123', 256), 'Bintang Alfath', 'petugas') ON DUPLICATE KEY
UPDATE nama_lengkap =
VALUES (nama_lengkap);

SELECT id, username, LEFT (password, 16) AS awal_hash, peran
FROM pengguna;
