package Bab10_JDBC.praktikum2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Koneksi {
    private static final String URL = System.getenv().getOrDefault(
            "PBO_DB_URL", "jdbc:mysql://localhost:3306/db_akademik");
    private static final String USER = System.getenv().getOrDefault("PBO_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("PBO_DB_PASSWORD", "");

    private Koneksi() {
    }

    public static Connection getKoneksi() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static Connection getConnection() throws SQLException {
        return getKoneksi();
    }
}
