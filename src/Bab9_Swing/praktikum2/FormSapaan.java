package Bab9_Swing.praktikum2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormSapaan extends JFrame {
    private final JTextField txtNama;
    private final JButton btnSapa;
    private final JButton btnHapus;
    private final JButton btnKeluar;
    private final JLabel lblHasil;

    public FormSapaan() {
        setTitle("Form Sapaan");
        setSize(420, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
        add(new JLabel("Nama:"));
        txtNama = new JTextField(20);
        add(txtNama);
        btnSapa = new JButton("Sapa");
        btnHapus = new JButton("Hapus");
        btnKeluar = new JButton("Keluar");
        add(btnSapa);
        add(btnHapus);
        add(btnKeluar);
        lblHasil = new JLabel("Silakan isi nama Anda");
        add(lblHasil);
        // Cara 1: anonymous class
        btnSapa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblHasil.setText("Halo, " + txtNama.getText()
                        + "!");
            }
        });
        // Cara 2: lambda expression
        btnHapus.addActionListener(e -> {
            txtNama.setText("");
            lblHasil.setText("Silakan isi nama Anda");
        });
        // Cara 3: class tersendiri (implements ActionListener)
        btnKeluar.addActionListener(new TombolKeluar());
    }

    private class TombolKeluar implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
    }
}