package Bab10_JDBC.praktikum6;

import Bab10_JDBC.praktikum3.Mahasiswa;

import java.sql.SQLException;

public class DemoCariMahasiswa {
    static void main(String[] args) {
        String kataKunci = args.length == 0 ? "" : String.join(" ", args);
        try {
            for (Mahasiswa mahasiswa : new MahasiswaDAO().cari(kataKunci)) {
                System.out.printf("%s | %s | %s | %.2f%n",
                        mahasiswa.nim(), mahasiswa.nama(),
                        mahasiswa.prodi(), mahasiswa.ipk());
            }
        } catch (SQLException exception) {
            System.err.println("Pencarian gagal: " + exception.getMessage());
            System.exit(1);
        }
    }
}
