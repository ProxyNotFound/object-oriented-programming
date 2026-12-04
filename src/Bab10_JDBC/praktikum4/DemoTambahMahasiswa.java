package Bab10_JDBC.praktikum4;

import Bab10_JDBC.praktikum3.Mahasiswa;

import java.sql.SQLException;

public class DemoTambahMahasiswa {
    static void main(String[] args) {
        Mahasiswa mahasiswa = new Mahasiswa("231002", "Budi Santoso", "Sistem Informasi", 3.60);
        try {
            new MahasiswaDAO().tambah(mahasiswa);
            System.out.println("Data mahasiswa berhasil ditambahkan.");
        } catch (SQLException exception) {
            System.err.println("Data gagal ditambahkan: " + exception.getMessage());
            System.exit(1);
        }
    }
}
