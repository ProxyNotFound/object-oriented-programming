package Bab10_JDBC.praktikum3;

import java.sql.SQLException;

public class DemoMahasiswa {
    static void main(String[] args) {
        try {
            for (Mahasiswa mahasiswa : new MahasiswaDAO().ambilSemua()) {
                System.out.printf("%s | %s | %s | %.2f%n",
                        mahasiswa.nim(), mahasiswa.nama(),
                        mahasiswa.prodi(), mahasiswa.ipk());
            }
        } catch (SQLException exception) {
            System.err.println("Data mahasiswa gagal dibaca: " + exception.getMessage());
            System.exit(1);
        }
    }
}
