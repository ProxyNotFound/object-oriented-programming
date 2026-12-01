package Bab9_Swing.tugas;

import javax.swing.*;

public class DemoPerpustakaan {
    static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new PerpustakaanFrame().setVisible(true));
    }
}
