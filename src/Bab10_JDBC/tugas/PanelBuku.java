package Bab10_JDBC.tugas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public class PanelBuku extends JPanel {
    private final BukuDAO dao = new BukuDAO();
    private final JTextField kode = new JTextField(10);
    private final JTextField judul = new JTextField(18);
    private final JTextField penulis = new JTextField(14);
    private final JTextField tahun = new JTextField(5);
    private final JTextField stok = new JTextField(5);
    private final JTextField pencarian = new JTextField(14);
    private final JLabel jumlah = new JLabel("Jumlah buku: 0");
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Kode", "Judul", "Penulis", "Tahun", "Stok"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);
    private String kodeTerpilih;

    public PanelBuku() {
        this(true);
    }

    public PanelBuku(boolean bolehHapus) {
        setLayout(new BorderLayout(8, 8));
        JPanel form = new JPanel(new GridLayout(2, 5, 8, 6));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        form.add(new JLabel("Kode"));
        form.add(new JLabel("Judul"));
        form.add(new JLabel("Penulis"));
        form.add(new JLabel("Tahun"));
        form.add(new JLabel("Stok"));
        form.add(kode);
        form.add(judul);
        form.add(penulis);
        form.add(tahun);
        form.add(stok);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        JButton tambah = new JButton("Tambah");
        JButton ubah = new JButton("Ubah");
        JButton hapus = new JButton("Hapus");
        JButton bersihkan = new JButton("Bersihkan");
        JButton cari = new JButton("Cari");
        JButton semua = new JButton("Tampilkan Semua");
        hapus.setEnabled(bolehHapus);
        JPanel aksi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        aksi.add(tambah);
        aksi.add(ubah);
        aksi.add(hapus);
        aksi.add(bersihkan);
        aksi.add(new JLabel("Cari"));
        aksi.add(pencarian);
        aksi.add(cari);
        aksi.add(semua);
        aksi.add(jumlah);
        add(aksi, BorderLayout.SOUTH);

        tambah.addActionListener(event -> tambah());
        ubah.addActionListener(event -> ubah());
        hapus.addActionListener(event -> hapus());
        bersihkan.addActionListener(event -> bersihkanForm());
        cari.addActionListener(event -> muatData(pencarian.getText()));
        semua.addActionListener(event -> {
            pencarian.setText("");
            muatData("");
        });
        tabel.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                isiFormDariPilihan();
            }
        });
        muatData("");
    }

    private Buku bacaForm() {
        String nilaiKode = kode.getText().trim();
        String nilaiJudul = judul.getText().trim();
        String nilaiPenulis = penulis.getText().trim();
        String nilaiTahun = tahun.getText().trim();
        String nilaiStok = stok.getText().trim();
        if (nilaiKode.isEmpty() || nilaiJudul.isEmpty() || nilaiPenulis.isEmpty()
                || nilaiTahun.isEmpty() || nilaiStok.isEmpty()) {
            throw new IllegalArgumentException("Semua kolom data buku wajib diisi.");
        }
        int tahunTerbit;
        int jumlahStok;
        try {
            tahunTerbit = Integer.parseInt(nilaiTahun);
            jumlahStok = Integer.parseInt(nilaiStok);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Tahun dan stok harus berupa bilangan bulat.");
        }
        if (tahunTerbit < 1900 || tahunTerbit > 2100) {
            throw new IllegalArgumentException("Tahun harus berada antara 1900 dan 2100.");
        }
        if (jumlahStok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
        return new Buku(nilaiKode, nilaiJudul, nilaiPenulis, tahunTerbit, jumlahStok);
    }

    private void tambah() {
        try {
            dao.tambah(bacaForm());
            muatData("");
            bersihkanForm();
            tampilkanPesan("Data buku berhasil ditambahkan.");
        } catch (SQLIntegrityConstraintViolationException exception) {
            tampilkanError("Kode buku sudah digunakan.");
        } catch (IllegalArgumentException | SQLException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void ubah() {
        if (kodeTerpilih == null) {
            tampilkanPesan("Pilih baris buku yang akan diubah.");
            return;
        }
        try {
            if (dao.ubah(kodeTerpilih, bacaForm())) {
                muatData("");
                bersihkanForm();
                tampilkanPesan("Data buku berhasil diubah.");
            } else {
                tampilkanPesan("Data buku tidak ditemukan.");
            }
        } catch (SQLIntegrityConstraintViolationException exception) {
            tampilkanError("Kode buku sudah digunakan.");
        } catch (IllegalArgumentException | SQLException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void hapus() {
        if (kodeTerpilih == null) {
            tampilkanPesan("Pilih baris buku yang akan dihapus.");
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus buku dengan kode " + kodeTerpilih + "?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.hapus(kodeTerpilih);
            muatData("");
            bersihkanForm();
        } catch (SQLException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void muatData(String kataKunci) {
        try {
            List<Buku> daftar = kataKunci.trim().isEmpty()
                    ? dao.ambilSemua() : dao.cari(kataKunci);
            model.setRowCount(0);
            for (Buku buku : daftar) {
                model.addRow(new Object[]{buku.kode(), buku.judul(), buku.penulis(),
                        buku.tahun(), buku.stok()});
            }
            jumlah.setText("Jumlah buku: " + dao.hitungBuku());
        } catch (SQLException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void isiFormDariPilihan() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return;
        }
        kodeTerpilih = model.getValueAt(baris, 0).toString();
        kode.setText(kodeTerpilih);
        judul.setText(model.getValueAt(baris, 1).toString());
        penulis.setText(model.getValueAt(baris, 2).toString());
        tahun.setText(model.getValueAt(baris, 3).toString());
        stok.setText(model.getValueAt(baris, 4).toString());
    }

    private void bersihkanForm() {
        kodeTerpilih = null;
        kode.setText("");
        judul.setText("");
        penulis.setText("");
        tahun.setText("");
        stok.setText("");
        tabel.clearSelection();
    }

    private void tampilkanPesan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan);
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Operasi gagal",
                JOptionPane.ERROR_MESSAGE);
    }
}
