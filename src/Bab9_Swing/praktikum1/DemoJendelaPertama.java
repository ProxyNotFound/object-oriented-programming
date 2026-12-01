package Bab9_Swing.praktikum1;

import javax.swing.*;

public class DemoJendelaPertama {
    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JendelaPertama jendela = new JendelaPertama();
            jendela.setVisible(true);
        });
    }
}
