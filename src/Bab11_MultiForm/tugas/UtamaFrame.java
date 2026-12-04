package Bab11_MultiForm.tugas;

import Bab10_JDBC.tugas.BukuDAO;
import Bab10_JDBC.tugas.PanelBuku;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Supplier;

public class UtamaFrame extends JFrame {
    private final Petugas petugas;
    private final JTabbedPane tabs = new JTabbedPane();

    public UtamaFrame(Petugas petugas) {
        this.petugas = petugas;
        setTitle("Perpustakaan - " + petugas.namaLengkap());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1000, 620);
        setLocationRelativeTo(null);
        tabs.addTab("Beranda", buatBeranda());
        add(tabs, BorderLayout.CENTER);
        setJMenuBar(buatMenuBar());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                keluar();
            }
        });
    }

    private JPanel buatBeranda() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Selamat datang, " + petugas.namaLengkap()));
        panel.add(new JLabel("Username: " + petugas.username()));
        panel.add(new JLabel("Peran: " + petugas.peran()));
        panel.add(new JLabel("Waktu login: " + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"))));
        try {
            panel.add(new JLabel("Jumlah buku: " + new BukuDAO().hitungBuku()));
        } catch (SQLException exception) {
            tampilkanError(exception);
            panel.add(new JLabel("Jumlah buku: tidak dapat dimuat"));
        }
        return panel;
    }

    private JMenuBar buatMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem gantiPassword = new JMenuItem("Ganti Password");
        JMenuItem tutupTab = new JMenuItem("Tutup Tab");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem keluar = new JMenuItem("Keluar");
        file.add(gantiPassword);
        file.add(tutupTab);
        file.add(logout);
        file.add(keluar);

        JMenu data = new JMenu("Data");
        JMenuItem dataBuku = new JMenuItem("Data Buku");
        data.add(dataBuku);

        JMenu admin = new JMenu("Admin");
        JMenuItem kelolaPetugas = new JMenuItem("Kelola Petugas");
        admin.add(kelolaPetugas);
        admin.setEnabled(petugas.isAdmin());

        JMenu bantuan = new JMenu("Bantuan");
        JMenuItem tentang = new JMenuItem("Tentang");
        bantuan.add(tentang);
        bar.add(file);
        bar.add(data);
        bar.add(admin);
        bar.add(bantuan);

        gantiPassword.addActionListener(event ->
                new DialogGantiPassword(this, petugas).setVisible(true));
        tutupTab.addActionListener(event -> tutupTab());
        logout.addActionListener(event -> logout());
        keluar.addActionListener(event -> keluar());
        dataBuku.addActionListener(event ->
                bukaTab("Data Buku", () -> new PanelBuku(petugas.isAdmin())));
        kelolaPetugas.addActionListener(event ->
                new DialogKelolaPetugas(this, petugas).setVisible(true));
        tentang.addActionListener(event -> JOptionPane.showMessageDialog(this,
                "Aplikasi Perpustakaan - Praktikum PBO", "Tentang",
                JOptionPane.INFORMATION_MESSAGE));
        return bar;
    }

    private void bukaTab(String judul, Supplier<java.awt.Component> pembuatIsi) {
        for (int i = 0; i < tabs.getTabCount(); i++) {
            if (judul.equals(tabs.getTitleAt(i))) {
                tabs.setSelectedIndex(i);
                return;
            }
        }
        java.awt.Component isi = pembuatIsi.get();
        tabs.addTab(judul, isi);
        tabs.setSelectedComponent(isi);
    }

    private void tutupTab() {
        int tabTerpilih = tabs.getSelectedIndex();
        if (tabTerpilih > 0) {
            tabs.removeTabAt(tabTerpilih);
        }
    }

    private void logout() {
        int pilihan = JOptionPane.showConfirmDialog(this, "Logout dari aplikasi?",
                "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (pilihan == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }

    private void keluar() {
        int pilihan = JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi?",
                "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
        if (pilihan == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    private void tampilkanError(Exception exception) {
        JOptionPane.showMessageDialog(this, exception.getMessage(),
                "Operasi gagal", JOptionPane.ERROR_MESSAGE);
    }
}
