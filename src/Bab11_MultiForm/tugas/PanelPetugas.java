package Bab11_MultiForm.tugas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PanelPetugas extends JPanel {
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Username", "Nama Lengkap", "Peran"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    public PanelPetugas() {
        setLayout(new BorderLayout());
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        muatData();
    }

    public int getIdTerpilih() {
        int baris = tabel.getSelectedRow();
        return baris < 0 ? -1 : (int) model.getValueAt(baris, 0);
    }

    public void muatData() {
        try {
            List<Petugas> daftar = new PetugasDAO().ambilSemua();
            model.setRowCount(0);
            for (Petugas petugas : daftar) {
                model.addRow(new Object[]{petugas.id(), petugas.username(),
                        petugas.namaLengkap(), petugas.peran()});
            }
        } catch (SQLException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Gagal memuat data petugas", JOptionPane.ERROR_MESSAGE);
        }
    }
}
