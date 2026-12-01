package Bab9_Swing.tugas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PerpustakaanFrame extends JFrame {
    private final ArrayList<Koleksi> daftar = new ArrayList<>();
    private final ArrayList<Koleksi> tampil = new ArrayList<>();

    private final JTextField txtKode;
    private final JTextField txtJudul;
    private final JTextField txtInfo;
    private final JTextField txtCari;

    private final JComboBox<String> cmbJenis;
    private final JTable tabel;
    private final DefaultTableModel model;

    public PerpustakaanFrame() {
        setTitle("Perpustakaan Mini");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // BAGIAN ATAS: FORM
        JPanel panelForm = new JPanel(new GridLayout(2, 4, 10, 10));
        panelForm.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 5, 10));

        txtKode = new JTextField();
        txtJudul = new JTextField();
        txtInfo = new JTextField();

        cmbJenis = new JComboBox<>(new String[]{"Buku", "Majalah"});

        panelForm.add(new JLabel("Kode"));
        panelForm.add(txtKode);
        panelForm.add(new JLabel("Judul"));
        panelForm.add(txtJudul);

        panelForm.add(new JLabel("Jenis"));
        panelForm.add(cmbJenis);
        panelForm.add(new JLabel("Penulis / Edisi"));
        panelForm.add(txtInfo);

        add(panelForm, BorderLayout.NORTH);

        // BAGIAN TENGAH: TABEL
        String[] kolom = {"Kode", "Judul", "Jenis", "Status"};

        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        // BAGIAN BAWAH: TOMBOL
        JButton btnTambah = new JButton("Tambah");
        JButton btnPinjam = new JButton("Pinjam");
        JButton btnKembali = new JButton("Kembalikan");
        JButton btnHapus = new JButton("Hapus");
        JButton btnCari = new JButton("Cari");

        txtCari = new JTextField(12);

        JPanel panelTombol = new JPanel(new FlowLayout());

        panelTombol.add(btnTambah);
        panelTombol.add(btnPinjam);
        panelTombol.add(btnKembali);
        panelTombol.add(btnHapus);
        panelTombol.add(new JLabel("Cari"));
        panelTombol.add(txtCari);
        panelTombol.add(btnCari);

        add(panelTombol, BorderLayout.SOUTH);

        // EVENT
        btnTambah.addActionListener(e -> tambah());
        btnPinjam.addActionListener(e -> pinjam());
        btnKembali.addActionListener(e -> kembalikan());
        btnHapus.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());

        // DATA AWAL
        daftar.add(new Buku("B01", "Pemrograman Java", "Andi"));
        daftar.add(new Buku("B02", "Basis Data", "Budi"));
        daftar.add(new Majalah("M01", "Info Komputer", "Edisi 1"));

        tampilkanData(daftar);
    }

    private void tampilkanData(ArrayList<Koleksi> data) {
        model.setRowCount(0);
        tampil.clear();

        for (Koleksi k : data) {
            model.addRow(new Object[]{
                    k.getKode(),
                    k.getJudul(),
                    k.getJenis(),
                    k.isDipinjam() ? "Dipinjam" : "Tersedia"
            });

            tampil.add(k);
        }
    }

    private void tambah() {
        String kode = txtKode.getText().trim();
        String judul = txtJudul.getText().trim();
        String info = txtInfo.getText().trim();
        String jenis = cmbJenis.getSelectedItem().toString();

        if (kode.isEmpty() || judul.isEmpty() || info.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Semua isian wajib diisi",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        for (Koleksi k : daftar) {
            if (k.getKode().equalsIgnoreCase(kode)) {
                JOptionPane.showMessageDialog(this,
                        "Kode koleksi sudah digunakan",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        if (jenis.equals("Buku")) {
            daftar.add(new Buku(kode, judul, info));
        } else {
            daftar.add(new Majalah(kode, judul, info));
        }

        tampilkanData(daftar);
        kosongkanForm();
    }

    private void pinjam() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih koleksi yang ingin dipinjam");
            return;
        }

        Koleksi k = tampil.get(baris);

        if (k.isDipinjam()) {
            JOptionPane.showMessageDialog(this,
                    "Koleksi sedang dipinjam");
            return;
        }

        k.pinjam();
        tampilkanData(daftar);
    }

    private void kembalikan() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih koleksi yang ingin dikembalikan");
            return;
        }

        Koleksi k = tampil.get(baris);

        if (!k.isDipinjam()) {
            JOptionPane.showMessageDialog(this,
                    "Koleksi belum dipinjam");
            return;
        }

        k.kembalikan();
        tampilkanData(daftar);
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih koleksi yang ingin dihapus");
            return;
        }

        Koleksi k = tampil.get(baris);

        if (k.isDipinjam()) {
            JOptionPane.showMessageDialog(this,
                    "Koleksi yang sedang dipinjam tidak dapat dihapus");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus koleksi " + k.getJudul() + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (pilihan == JOptionPane.YES_OPTION) {
            daftar.remove(k);
            tampilkanData(daftar);
        }
    }

    private void cari() {
        String kata = txtCari.getText().trim();

        if (kata.isEmpty()) {
            tampilkanData(daftar);
            return;
        }

        ArrayList<Koleksi> hasil = new ArrayList<>();

        for (Koleksi k : daftar) {
            if (k.cocok(kata)) {
                hasil.add(k);
            }
        }

        tampilkanData(hasil);
    }

    private void kosongkanForm() {
        txtKode.setText("");
        txtJudul.setText("");
        txtInfo.setText("");
        cmbJenis.setSelectedIndex(0);
        txtKode.requestFocus();
    }
}