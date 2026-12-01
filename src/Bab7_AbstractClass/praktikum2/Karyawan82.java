package Bab7_AbstractClass.praktikum2;

public abstract class Karyawan82 {
    private final String nama;
    private final double gajiPokok;

    public Karyawan82(String nama, double gajiPokok) {
        this.nama = nama;
        if (gajiPokok >= 0) {
            this.gajiPokok = gajiPokok;
        } else {
            this.gajiPokok = 0;
        }
    }

    public String getNama() {
        return nama;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public abstract double hitungGaji();

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Gaji pokok: Rp" + gajiPokok);
        System.out.println("Total gaji: Rp" + hitungGaji());
    }
}
