package Bab11_MultiForm.praktikum2;

import javax.swing.*;

public class FormUtama extends JFrame {
    public FormUtama(Pengguna pengguna) {
        setTitle("Beranda");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 180);
        setLocationRelativeTo(null);
        add(new JLabel("Selamat datang, " + pengguna.namaLengkap(),
                SwingConstants.CENTER));
    }
}
