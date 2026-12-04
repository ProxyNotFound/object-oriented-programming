package Bab10_JDBC.praktikum3;

import Bab10_JDBC.praktikum2.Koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {
    public List<Mahasiswa> ambilSemua() throws SQLException {
        String sql = "SELECT nim, nama, prodi, ipk FROM mahasiswa ORDER BY nim";
        List<Mahasiswa> mahasiswa = new ArrayList<>();

        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                mahasiswa.add(new Mahasiswa(
                        result.getString("nim"),
                        result.getString("nama"),
                        result.getString("prodi"),
                        result.getDouble("ipk")));
            }
        }
        return mahasiswa;
    }
}
