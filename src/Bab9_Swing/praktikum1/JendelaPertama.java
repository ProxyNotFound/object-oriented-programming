package Bab9_Swing.praktikum1;

import javax.swing.*;
import java.awt.*;

public class JendelaPertama extends JFrame {
    private final JLabel lblJudul;
    private final JButton btnOk;

    public JendelaPertama() {
        setTitle("Jendela Pertama");
        setSize(400, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 30));
        lblJudul = new JLabel("Halo, ini jendela Swing pertama!");
        btnOk = new JButton("OK");
        add(lblJudul);
        add(btnOk);
    }
}
