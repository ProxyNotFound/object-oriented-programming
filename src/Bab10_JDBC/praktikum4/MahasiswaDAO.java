package Bab10_JDBC.praktikum4;

import Bab10_JDBC.praktikum2.Koneksi;
import Bab10_JDBC.praktikum3.Mahasiswa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MahasiswaDAO {
    public void tambah(Mahasiswa mahasiswa) throws SQLException {
        String sql = "INSERT INTO mahasiswa (nim, nama, prodi, ipk) VALUES (?, ?, ?, ?)";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, mahasiswa.nim());
            statement.setString(2, mahasiswa.nama());
            statement.setString(3, mahasiswa.prodi());
            statement.setDouble(4, mahasiswa.ipk());
            statement.executeUpdate();
        }
    }
}
