package Bab10_JDBC.praktikum6;

import Bab10_JDBC.praktikum2.Koneksi;
import Bab10_JDBC.praktikum3.Mahasiswa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {
    public List<Mahasiswa> cari(String kataKunci) throws SQLException {
        String sql = "SELECT nim, nama, prodi, ipk FROM mahasiswa "
                + "WHERE nim LIKE ? OR nama LIKE ? OR prodi LIKE ? ORDER BY nim";
        String pola = "%" + kataKunci + "%";
        List<Mahasiswa> hasil = new ArrayList<>();

        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pola);
            statement.setString(2, pola);
            statement.setString(3, pola);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    hasil.add(new Mahasiswa(
                            result.getString("nim"),
                            result.getString("nama"),
                            result.getString("prodi"),
                            result.getDouble("ipk")));
                }
            }
        }
        return hasil;
    }
}
