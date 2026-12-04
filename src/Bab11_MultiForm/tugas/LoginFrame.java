package Bab11_MultiForm.tugas;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Arrays;

public class LoginFrame extends JFrame {
    private final JTextField username = new JTextField();
    private final JPasswordField password = new JPasswordField();
    private final JButton login = new JButton("Login");
    private int percobaanGagal;

    public LoginFrame() {
        setTitle("Login Perpustakaan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 190);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.add(new JLabel("Username"));
        form.add(username);
        form.add(new JLabel("Password"));
        form.add(password);
        JButton keluar = new JButton("Keluar");
        form.add(login);
        form.add(keluar);
        add(form);
        getRootPane().setDefaultButton(login);
        login.addActionListener(event -> masuk());
        keluar.addActionListener(event -> dispose());
    }

    private void masuk() {
        char[] kataSandi = password.getPassword();
        try {
            Petugas petugas = new PetugasDAO().login(username.getText(), kataSandi);
            if (petugas == null) {
                percobaanGagal++;
                JOptionPane.showMessageDialog(this, "Username atau password salah.",
                        "Login gagal", JOptionPane.ERROR_MESSAGE);
                password.setText("");
                if (percobaanGagal >= 3) {
                    JOptionPane.showMessageDialog(this, "Batas percobaan login tercapai.");
                    dispose();
                }
                return;
            }
            new UtamaFrame(petugas).setVisible(true);
            dispose();
        } catch (SQLException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Koneksi database gagal", JOptionPane.ERROR_MESSAGE);
        } finally {
            Arrays.fill(kataSandi, '\0');
        }
    }
}
