package Bab9_Swing.praktikum4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class KalkulatorSwing extends JFrame {
    private final JTextField txtAngka1;
    private final JTextField txtAngka2;
    private final JLabel lblHasil;

    public KalkulatorSwing() {
        setTitle("Kalkulator Sederhana");
        setSize(380, 260);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(
                new GridLayout(2, 2, 10, 10));
        panelInput.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 5, 15));

        txtAngka1 = new JTextField();
        txtAngka2 = new JTextField();

        panelInput.add(new JLabel("Angka pertama"));
        panelInput.add(txtAngka1);
        panelInput.add(new JLabel("Angka kedua"));
        panelInput.add(txtAngka2);

        add(panelInput, BorderLayout.NORTH);

        JPanel panelTombol = new JPanel(new FlowLayout());
        panelTombol.add(buatTombol("+", '+'));
        panelTombol.add(buatTombol("-", '-'));
        panelTombol.add(buatTombol("x", '*'));
        panelTombol.add(buatTombol(":", '/'));

        add(panelTombol, BorderLayout.CENTER);

        lblHasil = new JLabel("Hasil: -", SwingConstants.CENTER);
        lblHasil.setFont(new Font("SansSerif", Font.BOLD, 16));

        JButton btnKeluar = new JButton("Keluar");
        btnKeluar.addActionListener(e -> keluar());

        JPanel panelBawah = new JPanel(new GridLayout(2, 1, 5, 5));
        panelBawah.setBorder(
                BorderFactory.createEmptyBorder(0, 15, 15, 15));
        panelBawah.add(lblHasil);
        panelBawah.add(btnKeluar);

        add(panelBawah, BorderLayout.SOUTH);

        // Tombol silang pada jendela juga meminta konfirmasi
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                keluar();
            }
        });
    }

    private JButton buatTombol(String teks, char operator) {
        JButton tombol = new JButton(teks);
        tombol.addActionListener(e -> hitung(operator));
        return tombol;
    }

    private void hitung(char operator) {
        double a;
        double b;

        try {
            a = Double.parseDouble(txtAngka1.getText().trim());
            b = Double.parseDouble(txtAngka2.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Masukkan angka yang valid!",
                    "Input Tidak Valid",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        double hasil;

        if (operator == '+') {
            hasil = a + b;
        } else if (operator == '-') {
            hasil = a - b;
        } else if (operator == '*') {
            hasil = a * b;
        } else {
            if (b == 0) {
                JOptionPane.showMessageDialog(this,
                        "Tidak dapat membagi dengan nol!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            hasil = a / b;
        }

        lblHasil.setText("Hasil: " + hasil);
    }

    private void keluar() {
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Yakin ingin keluar?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}