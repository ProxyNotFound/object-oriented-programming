package Bab9_Swing.praktikum3;

import javax.swing.*;
import java.awt.*;

public class FormPendaftaran extends JFrame {
    private final JTextField txtNama;
    private final JRadioButton rbLaki;
    private final JRadioButton rbPerempuan;
    private final JComboBox<String> cmbProdi;
    private final JCheckBox cbPemrograman;
    private final JCheckBox cbJaringan;
    private final JButton btnSimpan;
    private final JButton btnReset;
    private final JTextArea txtHasil;

    public FormPendaftaran() {
        setTitle("Form Pendaftaran");
        setSize(640, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        // NORTH: judul
        JLabel lblJudul = new JLabel("FORM PENDAFTARAN",
                SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblJudul, BorderLayout.NORTH);
        // CENTER: form isian (GridLayout 4 baris x 2 kolom)
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 5));
        txtNama = new JTextField();
        rbLaki = new JRadioButton("Laki-laki");
        rbPerempuan = new JRadioButton("Perempuan");
        ButtonGroup grupJk = new ButtonGroup();
        grupJk.add(rbLaki);
        grupJk.add(rbPerempuan);
        JPanel panelJk = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelJk.add(rbLaki);
        panelJk.add(rbPerempuan);
        String[] prodi = {"Informatika", "Sistem Informasi",
                "Teknik Elektro"};
        cmbProdi = new JComboBox<>(prodi);
        cbPemrograman = new JCheckBox("Pemrograman");
        cbJaringan = new JCheckBox("Jaringan");
        JPanel panelMinat = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelMinat.add(cbPemrograman);
        panelMinat.add(cbJaringan);
        panelForm.add(new JLabel("Nama"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Jenis Kelamin"));
        panelForm.add(panelJk);
        panelForm.add(new JLabel("Program Studi"));
        panelForm.add(cmbProdi);
        panelForm.add(new JLabel("Minat"));
        panelForm.add(panelMinat);
        add(panelForm, BorderLayout.CENTER);
        // EAST: area hasil
        txtHasil = new JTextArea();
        txtHasil.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtHasil);
        scroll.setPreferredSize(new Dimension(230, 0));
        add(scroll, BorderLayout.EAST);
        // SOUTH: tombol
        btnSimpan = new JButton("Simpan");
        btnReset = new JButton("Reset");
        JPanel panelTombol = new JPanel(new FlowLayout());
        panelTombol.add(btnSimpan);
        panelTombol.add(btnReset);
        add(panelTombol, BorderLayout.SOUTH);
        btnSimpan.addActionListener(e -> simpan());
        btnReset.addActionListener(e -> reset());
    }

    private void simpan() {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            txtHasil.append("Nama tidak boleh kosong\n\n");
            return;
        }
        if (!rbLaki.isSelected() && !rbPerempuan.isSelected()) {
            txtHasil.append("Jenis kelamin harus dipilih\n\n");
            return;
        }
        String jk = rbLaki.isSelected() ? "Laki-laki" : "Perempuan";
        String minat = "";
        if (cbPemrograman.isSelected()) {
            minat += "Pemrograman ";
        }
        if (cbJaringan.isSelected()) {
            minat += "Jaringan ";
        }
        if (minat.isEmpty()) {
            minat = "-";
        }
        txtHasil.append("Nama : " + nama + "\n");
        txtHasil.append("JK : " + jk + "\n");
        txtHasil.append("Prodi : " + cmbProdi.getSelectedItem()
                + "\n");
        txtHasil.append("Minat : " + minat.trim() + "\n\n");
    }

    private void reset() {
        txtNama.setText("");
        cmbProdi.setSelectedIndex(0);
        cbPemrograman.setSelected(false);
        cbJaringan.setSelected(false);
        txtHasil.setText("");
        txtNama.requestFocus();
    }
}
