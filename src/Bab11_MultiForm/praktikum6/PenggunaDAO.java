package Bab11_MultiForm.praktikum6;

import Bab10_JDBC.praktikum2.Koneksi;
import Bab11_MultiForm.praktikum1.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PenggunaDAO {
    public boolean ubahPassword(String username, char[] passwordLama, char[] passwordBaru)
            throws SQLException {
        String sql = "UPDATE pengguna SET password = ? "
                + "WHERE username = ? AND password = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, PasswordUtil.sha256(new String(passwordBaru)));
            statement.setString(2, username);
            statement.setString(3, PasswordUtil.sha256(new String(passwordLama)));
            return statement.executeUpdate() == 1;
        }
    }
}
