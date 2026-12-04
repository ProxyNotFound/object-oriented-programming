package Bab11_MultiForm.tugas;

import Bab10_JDBC.tugas.Koneksi;
import Bab11_MultiForm.praktikum1.PasswordUtil;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PetugasDAO {
    public Petugas login(String username, char[] password) throws SQLException {
        String sql = "SELECT id, username, password, nama_lengkap, peran "
                + "FROM petugas WHERE username = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username.trim());
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }
                byte[] hashTersimpan = result.getString("password")
                        .getBytes(StandardCharsets.UTF_8);
                byte[] hashMasukan = PasswordUtil.sha256(new String(password))
                        .getBytes(StandardCharsets.UTF_8);
                if (!MessageDigest.isEqual(hashTersimpan, hashMasukan)) {
                    return null;
                }
                return new Petugas(result.getInt("id"), result.getString("username"),
                        result.getString("nama_lengkap"), result.getString("peran"));
            }
        }
    }

    public List<Petugas> ambilSemua() throws SQLException {
        String sql = "SELECT id, username, nama_lengkap, peran FROM petugas ORDER BY username";
        List<Petugas> hasil = new ArrayList<>();
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                hasil.add(new Petugas(result.getInt("id"), result.getString("username"),
                        result.getString("nama_lengkap"), result.getString("peran")));
            }
        }
        return hasil;
    }

    public void tambah(String username, char[] password, String namaLengkap, String peran)
            throws SQLException {
        String sql = "INSERT INTO petugas (username, password, nama_lengkap, peran) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username.trim());
            statement.setString(2, PasswordUtil.sha256(new String(password)));
            statement.setString(3, namaLengkap.trim());
            statement.setString(4, peran);
            statement.executeUpdate();
        }
    }

    public boolean hapus(int id) throws SQLException {
        String sql = "DELETE FROM petugas WHERE id = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() == 1;
        }
    }

    public boolean ubahPassword(String username, char[] passwordLama, char[] passwordBaru)
            throws SQLException {
        String selectSql = "SELECT password FROM petugas WHERE username = ?";
        String updateSql = "UPDATE petugas SET password = ? WHERE username = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement select = connection.prepareStatement(selectSql)) {
            select.setString(1, username);
            try (ResultSet result = select.executeQuery()) {
                if (!result.next()) {
                    return false;
                }
                byte[] tersimpan = result.getString("password")
                        .getBytes(StandardCharsets.UTF_8);
                byte[] lama = PasswordUtil.sha256(new String(passwordLama))
                        .getBytes(StandardCharsets.UTF_8);
                if (!MessageDigest.isEqual(tersimpan, lama)) {
                    return false;
                }
            }
            try (PreparedStatement update = connection.prepareStatement(updateSql)) {
                update.setString(1, PasswordUtil.sha256(new String(passwordBaru)));
                update.setString(2, username);
                return update.executeUpdate() == 1;
            }
        }
    }
}
