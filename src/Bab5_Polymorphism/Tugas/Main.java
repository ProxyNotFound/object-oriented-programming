package Bab5_Polymorphism.tugas;

public class Main {
    static void main(String[] args) {
        Shape persegi = new Persegi(7);
        Shape lingkaran = new Lingkaran(12);

        System.out.println("Luas persegi = " + persegi.hitungLuas());
        System.out.println("Luas lingkaran = " + lingkaran.hitungLuas());
    }
}