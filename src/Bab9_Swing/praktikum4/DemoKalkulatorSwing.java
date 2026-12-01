package Bab9_Swing.praktikum4;

import javax.swing.*;

public class DemoKalkulatorSwing {
    static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new KalkulatorSwing().setVisible(true));
    }
}
