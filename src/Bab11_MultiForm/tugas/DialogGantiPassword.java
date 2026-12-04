package Bab11_MultiForm.tugas;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Arrays;

public class DialogGantiPassword extends JDialog {
    private final Petugas petugas;
    private final JPasswordField passwordLama = new JPasswordField();
    private final JPasswordField passwordBaru = new JPasswordField();
    private final JPasswordField konfirmasi = new JPasswordField();

    public DialogGantiPassword(Frame pemilik, Petugas petugas) {
        super(pemilik, "Ganti Password", true);
        this.petugas = petugas;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(380, 210);
        setLocationRelativeTo(pemilik);

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.add(new JLabel("Password lama"));
        form.add(passwordLama);
        form.add(new JLabel("Password baru"));
        form.add(passwordBaru);
        form.add(new JLabel("Konfirmasi password"));
        form.add(konfirmasi);
        JButton simpan = new JButton("Simpan");
        JButton batal = new JButton("Batal");
        form.add(simpan);
        form.add(batal);
        add(form);
        simpan.addActionListener(event -> simpan());
        batal.addActionListener(event -> dispose());
    }

    private void simpan() {
        char[] lama = passwordLama.getPassword();
        char[] baru = passwordBaru.getPassword();
        char[] ulang = konfirmasi.getPassword();
        try {
            if (lama.length == 0 || baru.length == 0 || ulang.length == 0) {
                JOptionPane.showMessageDialog(this, "Semua kolom password wajib diisi.");
                return;
            }
            if (baru.length < 6) {
                JOptionPane.showMessageDialog(this, "Password baru minimal 6 karakter.");
                return;
            }
            if (!Arrays.equals(baru, ulang)) {
                JOptionPane.showMessageDialog(this, "Konfirmasi password tidak sama.");
                return;
            }
            if (!new PetugasDAO().ubahPassword(petugas.username(), lama, baru)) {
                JOptionPane.showMessageDialog(this, "Password lama salah.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Password berhasil diubah.");
            dispose();
        } catch (SQLException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Gagal mengubah password", JOptionPane.ERROR_MESSAGE);
        } finally {
            Arrays.fill(lama, '\0');
            Arrays.fill(baru, '\0');
            Arrays.fill(ulang, '\0');
        }
    }
}
