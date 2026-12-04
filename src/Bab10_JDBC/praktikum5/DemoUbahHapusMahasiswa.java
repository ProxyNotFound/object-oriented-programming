package Bab10_JDBC.praktikum5;

import java.sql.SQLException;

public class DemoUbahHapusMahasiswa {
    static void main(String[] args) {
        MahasiswaDAO dao = new MahasiswaDAO();
        try {
            boolean diubah = dao.ubah("231002", "Budi Santoso", "Informatika", 3.80);
            System.out.println(diubah ? "Data berhasil diubah." : "NIM tidak ditemukan.");
            // Aktifkan baris berikut untuk menghapus data berdasarkan NIM.
            // System.out.println(dao.hapus("231002") ? "Data dihapus." : "NIM tidak ditemukan.");
        } catch (SQLException exception) {
            System.err.println("Operasi database gagal: " + exception.getMessage());
            System.exit(1);
        }
    }
}
