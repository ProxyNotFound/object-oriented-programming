package Bab10_JDBC.tugas;

import javax.swing.*;

public class PerpustakaanFrame extends JFrame {
    public PerpustakaanFrame() {
        setTitle("Data Buku Perpustakaan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 560);
        setLocationRelativeTo(null);
        add(new PanelBuku());
    }
}
