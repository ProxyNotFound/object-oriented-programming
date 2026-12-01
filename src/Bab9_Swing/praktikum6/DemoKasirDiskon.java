package Bab9_Swing.praktikum6;

import javax.swing.*;

public class DemoKasirDiskon {
    static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new KasirDiskon().setVisible(true));
    }
}
