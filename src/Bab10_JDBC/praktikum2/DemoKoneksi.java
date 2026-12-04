package Bab10_JDBC.praktikum2;

import java.sql.Connection;
import java.sql.SQLException;

public class DemoKoneksi {
    static void main(String[] args) {
        try (Connection connection = Koneksi.getKoneksi()) {
            System.out.println("Koneksi berhasil ke " + connection.getCatalog());
        } catch (SQLException exception) {
            System.err.println("Koneksi database gagal: " + exception.getMessage());
            System.exit(1);
        }
    }
}
