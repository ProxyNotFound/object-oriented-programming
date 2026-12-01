package Bab7_AbstractClass.praktikum2;

public class KaryawanKontrak82 extends Karyawan82 {
    private final double bonusProyek;

    public KaryawanKontrak82(String nama, double gajiPokok, double bonusProyek) {
        super(nama, gajiPokok);
        this.bonusProyek = bonusProyek;
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok() + bonusProyek;
    }
}
