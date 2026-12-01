package Bab9_Swing.praktikum3;

import javax.swing.*;

public class DemoFormPendaftaran {
    static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new FormPendaftaran().setVisible(true));
    }
}
