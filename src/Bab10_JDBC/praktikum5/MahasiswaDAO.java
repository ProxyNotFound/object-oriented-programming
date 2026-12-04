package Bab10_JDBC.praktikum5;

import Bab10_JDBC.praktikum2.Koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MahasiswaDAO {
    public boolean ubah(String nim, String nama, String prodi, double ipk) throws SQLException {
        String sql = "UPDATE mahasiswa SET nama = ?, prodi = ?, ipk = ? WHERE nim = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, nama);
            statement.setString(2, prodi);
            statement.setDouble(3, ipk);
            statement.setString(4, nim);
            return statement.executeUpdate() == 1;
        }
    }

    public boolean hapus(String nim) throws SQLException {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, nim);
            return statement.executeUpdate() == 1;
        }
    }
}
