package Bab5_Polymorphism.praktikum6;

public class Persegi6 extends BangunDatar6 {
    double sisi;

    Persegi6(double sisi) {
        this.sisi = sisi;
    }

    @Override
    double hitungLuas() {
        return sisi * sisi;
    }
}
