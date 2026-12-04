package Bab11_MultiForm.praktikum4;

import Bab11_MultiForm.praktikum2.Pengguna;
import Bab11_MultiForm.praktikum2.PenggunaDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PanelTabelPengguna extends JPanel {
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Username", "Nama Lengkap", "Peran"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public PanelTabelPengguna() {
        setLayout(new BorderLayout());
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        muatData();
    }

    private void muatData() {
        try {
            List<Pengguna> daftar = new PenggunaDAO().ambilSemua();
            for (Pengguna pengguna : daftar) {
                model.addRow(new Object[]{pengguna.id(), pengguna.username(),
                        pengguna.namaLengkap(), pengguna.peran()});
            }
        } catch (SQLException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Gagal memuat pengguna", JOptionPane.ERROR_MESSAGE);
        }
    }
}
