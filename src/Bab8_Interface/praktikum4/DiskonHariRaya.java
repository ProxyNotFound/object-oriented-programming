package Bab8_Interface.praktikum4;

public class DiskonHariRaya implements Diskon {
    @Override
    public String getNama() {
        return "Diskon Hari Raya";
    }

    @Override
    public double hitungDiskon(double total) {
        return total * 20 / 100;
    }
}
