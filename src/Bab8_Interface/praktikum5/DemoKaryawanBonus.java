package Bab8_Interface.praktikum5;

public class DemoKaryawanBonus {
    static void main(String[] args) {
        Karyawan[] daftar = {
                new KaryawanTetap("Budi", 5000000),
                new KaryawanKontrak("Siti", 4000000)
        };
        for (Karyawan k : daftar) {
            k.tampilkanInfo();
            if (k instanceof PenerimaBonus pb) {
                System.out.println("Bonus: Rp" + pb.hitungBonus());
            } else {
                System.out.println("Tidak menerima bonus");
            }
            System.out.println();
        }
    }
}