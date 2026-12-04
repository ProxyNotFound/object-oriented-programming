package Bab11_MultiForm.praktikum3;

import Bab11_MultiForm.praktikum2.Pengguna;
import Bab11_MultiForm.praktikum2.PenggunaDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class DemoMultiForm {
    static void main(String[] args) {
        SwingUtilities.invokeLater(DemoMultiForm::tampilkanLogin);
    }

    private static void tampilkanLogin() {
        JFrame frame = new JFrame("Login Multi-Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(360, 180);
        frame.setLocationRelativeTo(null);
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        JButton masuk = new JButton("Masuk");
        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.add(new JLabel("Username"));
        form.add(username);
        form.add(new JLabel("Password"));
        form.add(password);
        form.add(masuk);
        form.add(new JLabel());
        frame.add(form);
        masuk.addActionListener(event -> {
            char[] kataSandi = password.getPassword();
            try {
                Pengguna pengguna = new PenggunaDAO().login(
                        username.getText(), new String(kataSandi));
                if (pengguna == null) {
                    JOptionPane.showMessageDialog(frame, "Username atau password salah.");
                } else {
                    frame.dispose();
                    tampilkanUtama(pengguna);
                }
            } catch (SQLException exception) {
                JOptionPane.showMessageDialog(frame, exception.getMessage(),
                        "Koneksi database gagal", JOptionPane.ERROR_MESSAGE);
            } finally {
                java.util.Arrays.fill(kataSandi, '\0');
            }
        });
        password.addActionListener(event -> masuk.doClick());
        frame.setVisible(true);
    }

    private static void tampilkanUtama(Pengguna pengguna) {
        JFrame frame = new JFrame("Beranda - " + pengguna.namaLengkap());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        JMenu file = new JMenu("File");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem keluar = new JMenuItem("Keluar");
        file.add(logout);
        file.add(keluar);
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(file);
        frame.setJMenuBar(menuBar);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Beranda", new JLabel(
                "Selamat datang, " + pengguna.namaLengkap(), JLabel.CENTER));
        tabs.addTab("Tentang", new JLabel("Contoh navigasi antar-form", JLabel.CENTER));
        frame.add(tabs, BorderLayout.CENTER);
        logout.addActionListener(event -> {
            frame.dispose();
            tampilkanLogin();
        });
        keluar.addActionListener(event -> frame.dispose());
        frame.setVisible(true);
    }
}
