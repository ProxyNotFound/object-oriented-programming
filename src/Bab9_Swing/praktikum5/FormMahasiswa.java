package Bab9_Swing.praktikum5;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class FormMahasiswa extends JFrame {
    private final ArrayList<Mahasiswa> daftar = new ArrayList<>();
    private final JTextField txtNim;
    private final JTextField txtNama;
    private final JTextField txtIpk;
    private final JTable tabel;
    private final DefaultTableModel model;

    public FormMahasiswa() {
        setTitle("Data Mahasiswa");
        setSize(560, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelForm = new JPanel(new GridLayout(3, 2, 10, 10));
        panelForm.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 0, 15));

        txtNim = new JTextField();
        txtNama = new JTextField();
        txtIpk = new JTextField();

        panelForm.add(new JLabel("NIM"));
        panelForm.add(txtNim);
        panelForm.add(new JLabel("Nama"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("IPK (0.0 - 4.0)"));
        panelForm.add(txtIpk);

        add(panelForm, BorderLayout.NORTH);

        // Subclass anonim DefaultTableModel
        String[] kolom = {"NIM", "Nama", "IPK"};
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        JButton btnTambah = new JButton("Tambah");
        JButton btnHapus = new JButton("Hapus");

        JPanel panelTombol = new JPanel(new FlowLayout());
        panelTombol.add(btnTambah);
        panelTombol.add(btnHapus);
        add(panelTombol, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambah());
        btnHapus.addActionListener(e -> hapus());

        daftar.add(new Mahasiswa("A001", "Andi", 3.5));
        daftar.add(new Mahasiswa("A002", "Siti", 3.8));

        tampilkanData();
    }

    private void tampilkanData() {
        model.setRowCount(0);

        for (Mahasiswa m : daftar) {
            model.addRow(new Object[]{
                    m.nim(), m.nama(), m.ipk()
            });
        }
    }

    private void tambah() {
        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();

        if (nim.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "NIM dan nama wajib diisi",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double ipk;
        try {
            ipk = Double.parseDouble(txtIpk.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "IPK harus berupa angka",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (ipk < 0 || ipk > 4) {
            JOptionPane.showMessageDialog(this,
                    "IPK harus antara 0.0 dan 4.0",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (Mahasiswa m : daftar) {
            if (m.nim().equals(nim)) {
                JOptionPane.showMessageDialog(this,
                        "NIM sudah terdaftar",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        daftar.add(new Mahasiswa(nim, nama, ipk));
        tampilkanData();

        txtNim.setText("");
        txtNama.setText("");
        txtIpk.setText("");
        txtNim.requestFocus();
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih baris yang akan dihapus dahulu");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus data terpilih?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (pilihan == JOptionPane.YES_OPTION) {
            daftar.remove(baris);
            tampilkanData();
        }
    }
}