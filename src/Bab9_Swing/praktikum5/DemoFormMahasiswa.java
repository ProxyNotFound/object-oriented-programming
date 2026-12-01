package Bab9_Swing.praktikum5;

import javax.swing.*;

public class DemoFormMahasiswa {
    static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new FormMahasiswa().setVisible(true));
    }
}
