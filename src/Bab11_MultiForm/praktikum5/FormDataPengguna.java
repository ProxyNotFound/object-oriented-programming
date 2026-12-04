package Bab11_MultiForm.praktikum5;

import Bab11_MultiForm.praktikum2.Pengguna;
import Bab11_MultiForm.praktikum4.PanelTabelPengguna;

import javax.swing.*;
import java.awt.*;

public class FormDataPengguna extends JFrame {
    public FormDataPengguna(Pengguna pengguna) {
        setTitle("Data Pengguna");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(650, 400);
        setLocationRelativeTo(null);
        if (pengguna.isAdmin()) {
            add(new PanelTabelPengguna(), BorderLayout.CENTER);
        } else {
            add(new JLabel("Menu Daftar Pengguna hanya tersedia untuk admin.",
                    JLabel.CENTER), BorderLayout.CENTER);
        }
    }

    static void main(String[] args) {
        String peran = args.length == 0 ? "petugas" : args[0];
        Pengguna pengguna = new Pengguna(0, "demo", "Pengguna Demo", peran);
        if (!pengguna.isAdmin()) {
            JOptionPane.showMessageDialog(null,
                    "Akses ditolak: hanya admin yang dapat membuka data pengguna.");
            return;
        }
        javax.swing.SwingUtilities.invokeLater(
                () -> new FormDataPengguna(pengguna).setVisible(true));
    }
}
