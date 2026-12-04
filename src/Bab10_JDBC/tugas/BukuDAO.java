package Bab10_JDBC.tugas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BukuDAO {
    public List<Buku> ambilSemua() throws SQLException {
        String sql = "SELECT kode, judul, penulis, tahun, stok FROM buku ORDER BY kode";
        List<Buku> hasil = new ArrayList<>();
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                hasil.add(bacaBuku(result));
            }
        }
        return hasil;
    }

    public List<Buku> cari(String kataKunci) throws SQLException {
        String sql = "SELECT kode, judul, penulis, tahun, stok FROM buku "
                + "WHERE LOWER(kode) LIKE LOWER(?) OR LOWER(judul) LIKE LOWER(?) ORDER BY kode";
        String pola = "%" + kataKunci.trim() + "%";
        List<Buku> hasil = new ArrayList<>();

        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pola);
            statement.setString(2, pola);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    hasil.add(bacaBuku(result));
                }
            }
        }
        return hasil;
    }

    public void tambah(Buku buku) throws SQLException {
        String sql = "INSERT INTO buku (kode, judul, penulis, tahun, stok) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            isiParameter(statement, buku);
            statement.executeUpdate();
        }
    }

    public boolean ubah(String kodeLama, Buku buku) throws SQLException {
        String sql = "UPDATE buku SET kode = ?, judul = ?, penulis = ?, tahun = ?, stok = ? "
                + "WHERE kode = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, buku.kode());
            statement.setString(2, buku.judul());
            statement.setString(3, buku.penulis());
            statement.setInt(4, buku.tahun());
            statement.setInt(5, buku.stok());
            statement.setString(6, kodeLama);
            return statement.executeUpdate() == 1;
        }
    }

    public boolean hapus(String kode) throws SQLException {
        String sql = "DELETE FROM buku WHERE kode = ?";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, kode);
            return statement.executeUpdate() == 1;
        }
    }

    public int hitungBuku() throws SQLException {
        String sql = "SELECT COUNT(*) FROM buku";
        try (Connection connection = Koneksi.getKoneksi();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getInt(1);
        }
    }

    private void isiParameter(PreparedStatement statement, Buku buku) throws SQLException {
        statement.setString(1, buku.kode());
        statement.setString(2, buku.judul());
        statement.setString(3, buku.penulis());
        statement.setInt(4, buku.tahun());
        statement.setInt(5, buku.stok());
    }

    private Buku bacaBuku(ResultSet result) throws SQLException {
        return new Buku(result.getString("kode"), result.getString("judul"),
                result.getString("penulis"), result.getInt("tahun"), result.getInt("stok"));
    }
}
