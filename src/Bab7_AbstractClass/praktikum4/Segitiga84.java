package Bab7_AbstractClass.praktikum4;

import Bab7_AbstractClass.praktikum3.BangunDatar83;

public class Segitiga84 extends BangunDatar83 {
    private final double alas;
    private final double tinggi;

    public Segitiga84(double alas, double tinggi) {
        super("Segitiga");
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public double hitungKeliling() {
        double sisiMiring = Math.sqrt((alas * alas) + (tinggi * tinggi));
        return alas + tinggi + sisiMiring;
    }
}
