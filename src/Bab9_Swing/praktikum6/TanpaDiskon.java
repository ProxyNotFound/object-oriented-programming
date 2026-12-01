package Bab9_Swing.praktikum6;

public class TanpaDiskon implements Diskon {
    @Override
    public String getNama() {
        return "Tanpa Diskon";
    }

    @Override
    public double hitungDiskon(double total) {
        return 0;
    }
}
