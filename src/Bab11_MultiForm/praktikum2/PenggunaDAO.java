package Bab11_MultiForm.praktikum2;

import Bab10_JDBC.praktikum2.Koneksi;
import Bab11_MultiForm.praktikum1.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PenggunaDAO {
    public Pengguna login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, nama_lengkap, password, peran "
                + "FROM pengguna WHERE username = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username.trim());
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }
                String hashTersimpan = result.getString("password");
                String hashMasukan = PasswordUtil.sha256(password);
                if (!java.security.MessageDigest.isEqual(
                        hashTersimpan.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                        hashMasukan.getBytes(java.nio.charset.StandardCharsets.UTF_8))) {
                    return null;
                }
                return new Pengguna(result.getInt("id"), result.getString("username"),
                        result.getString("nama_lengkap"), result.getString("peran"));
            }
        }
    }

    public List<Pengguna> ambilSemua() throws SQLException {
        String sql = "SELECT id, username, nama_lengkap, peran FROM pengguna ORDER BY username";
        List<Pengguna> daftar = new ArrayList<>();
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                daftar.add(new Pengguna(result.getInt("id"), result.getString("username"),
                        result.getString("nama_lengkap"), result.getString("peran")));
            }
        }
        return daftar;
    }
}
