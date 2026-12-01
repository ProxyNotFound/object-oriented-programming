package Bab9_Swing.praktikum6;

import javax.swing.*;
import java.awt.*;

public class KasirDiskon extends JFrame {
    private final Diskon[] daftarDiskon = {
            new TanpaDiskon(),
            new DiskonMember(),
            new DiskonHariRaya()
    };

    private final JTextField txtTotal;
    private final JComboBox<String> cmbDiskon;
    private final JTextArea txtRincian;

    public KasirDiskon() {
        setTitle("Kasir dengan Diskon");
        setSize(380, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        String[] namaDiskon = new String[daftarDiskon.length];

        for (int i = 0; i < daftarDiskon.length; i++) {
            namaDiskon[i] = daftarDiskon[i].getNama();
        }

        cmbDiskon = new JComboBox<>(namaDiskon);
        txtTotal = new JTextField();

        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 10));
        panelForm.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 5, 15));

        panelForm.add(new JLabel("Total belanja (Rp)"));
        panelForm.add(txtTotal);
        panelForm.add(new JLabel("Jenis diskon"));
        panelForm.add(cmbDiskon);

        add(panelForm, BorderLayout.NORTH);

        txtRincian = new JTextArea();
        txtRincian.setEditable(false);
        txtRincian.setBorder(
                BorderFactory.createTitledBorder("Rincian"));

        add(txtRincian, BorderLayout.CENTER);

        JButton btnHitung = new JButton("Hitung");
        btnHitung.addActionListener(e -> hitung());

        JPanel panelTombol = new JPanel();
        panelTombol.add(btnHitung);

        add(panelTombol, BorderLayout.SOUTH);
    }

    private void hitung() {
        double total;

        try {
            total = Double.parseDouble(txtTotal.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Total belanja harus berupa angka",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (total <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Total belanja harus lebih dari nol",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Referensi bertipe interface
        Diskon diskon = daftarDiskon[cmbDiskon.getSelectedIndex()];
        double potongan = diskon.hitungDiskon(total);

        txtRincian.setText("");
        txtRincian.append("Jenis diskon : " + diskon.getNama()
                + "\n");
        txtRincian.append("Total belanja : Rp" + total + "\n");
        txtRincian.append("Potongan      : Rp" + potongan + "\n");
        txtRincian.append("Total bayar   : Rp" + (total - potongan)
                + "\n");
    }
}