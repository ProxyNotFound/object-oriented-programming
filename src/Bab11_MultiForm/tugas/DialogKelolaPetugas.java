package Bab11_MultiForm.tugas;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Arrays;

public class DialogKelolaPetugas extends JDialog {
    private final Petugas petugasAktif;
    private final PanelPetugas panelPetugas = new PanelPetugas();

    public DialogKelolaPetugas(Frame induk, Petugas petugasAktif) {
        super(induk, "Kelola Petugas", true);
        this.petugasAktif = petugasAktif;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(650, 400);
        setLocationRelativeTo(induk);
        add(panelPetugas, BorderLayout.CENTER);

        JButton tambah = new JButton("Tambah");
        JButton hapus = new JButton("Hapus");
        JButton tutup = new JButton("Tutup");
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombol.add(tambah);
        tombol.add(hapus);
        tombol.add(tutup);
        add(tombol, BorderLayout.SOUTH);
        tambah.addActionListener(event -> tambahPetugas());
        hapus.addActionListener(event -> hapusPetugas());
        tutup.addActionListener(event -> dispose());
    }

    private void tambahPetugas() {
        String username = JOptionPane.showInputDialog(this, "Username:");
        if (username == null) {
            return;
        }
        String nama = JOptionPane.showInputDialog(this, "Nama lengkap:");
        if (nama == null) {
            return;
        }
        char[] password = mintaPassword();
        if (password == null) {
            return;
        }
        String[] peran = {"petugas", "admin"};
        String pilihanPeran = (String) JOptionPane.showInputDialog(this, "Peran:",
                "Peran Petugas", JOptionPane.QUESTION_MESSAGE, null, peran, peran[0]);
        if (pilihanPeran == null) {
            Arrays.fill(password, '\0');
            return;
        }
        try {
            if (username.trim().isEmpty() || nama.trim().isEmpty() || password.length < 6) {
                JOptionPane.showMessageDialog(this,
                        "Username, nama, dan password minimal 6 karakter wajib diisi.");
                return;
            }
            new PetugasDAO().tambah(username, password, nama, pilihanPeran);
            panelPetugas.muatData();
        } catch (SQLIntegrityConstraintViolationException exception) {
            JOptionPane.showMessageDialog(this, "Username sudah digunakan.",
                    "Data duplikat", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException exception) {
            tampilkanError(exception);
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    private char[] mintaPassword() {
        javax.swing.JPasswordField field = new javax.swing.JPasswordField();
        int pilihan = JOptionPane.showConfirmDialog(this, field, "Password awal",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        return pilihan == JOptionPane.OK_OPTION ? field.getPassword() : null;
    }

    private void hapusPetugas() {
        int id = panelPetugas.getIdTerpilih();
        if (id < 0) {
            JOptionPane.showMessageDialog(this, "Pilih petugas yang akan dihapus.");
            return;
        }
        if (id == petugasAktif.id()) {
            JOptionPane.showMessageDialog(this, "Akun yang sedang digunakan tidak dapat dihapus.");
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(this, "Hapus petugas terpilih?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (new PetugasDAO().hapus(id)) {
                panelPetugas.muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Data petugas tidak ditemukan.");
            }
        } catch (SQLException exception) {
            tampilkanError(exception);
        }
    }

    private void tampilkanError(Exception exception) {
        JOptionPane.showMessageDialog(this, exception.getMessage(),
                "Operasi gagal", JOptionPane.ERROR_MESSAGE);
    }
}
