package Bab4_Inheritance.tugas;

public class PegawaiTetapT5 extends PegawaiT5 {
    private final double gajiBulanan;

    public PegawaiTetapT5(String nama, String id, double gajiBulanan) {
        super(nama, id);
        this.gajiBulanan = gajiBulanan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis        : Pegawai Tetap");
        System.out.println("Gaji Bulanan : Rp" + gajiBulanan);
    }

    @Override
    public double hitungPendapatan() {
        return gajiBulanan;
    }
}
