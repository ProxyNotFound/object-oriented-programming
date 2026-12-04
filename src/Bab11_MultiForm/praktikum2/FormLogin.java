package Bab11_MultiForm.praktikum2;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class FormLogin extends JFrame {
    private final JTextField username = new JTextField();
    private final JPasswordField password = new JPasswordField();
    private final PenggunaDAO penggunaDAO = new PenggunaDAO();

    public FormLogin() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(340, 180);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.add(new JLabel("Username"));
        form.add(username);
        form.add(new JLabel("Password"));
        form.add(password);
        JButton masuk = new JButton("Masuk");
        JButton keluar = new JButton("Keluar");
        form.add(masuk);
        form.add(keluar);
        add(form);

        masuk.addActionListener(event -> masuk());
        password.addActionListener(event -> masuk());
        keluar.addActionListener(event -> dispose());
    }

    private void masuk() {
        char[] kataSandi = password.getPassword();
        try {
            Pengguna pengguna = penggunaDAO.login(username.getText(), new String(kataSandi));
            if (pengguna == null) {
                JOptionPane.showMessageDialog(this, "Username atau password salah.",
                        "Login gagal", JOptionPane.ERROR_MESSAGE);
                password.setText("");
                return;
            }
            new FormUtama(pengguna).setVisible(true);
            dispose();
        } catch (SQLException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Koneksi database gagal", JOptionPane.ERROR_MESSAGE);
        } finally {
            java.util.Arrays.fill(kataSandi, '\0');
        }
    }
}
