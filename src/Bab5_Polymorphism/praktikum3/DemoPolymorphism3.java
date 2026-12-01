package Bab5_Polymorphism.praktikum3;

public class DemoPolymorphism3 {
    static void main(String[] args) {
        Hewan2 hewan1 = new Kucing2();
        Hewan2 hewan2 = new Anjing2();
        hewan1.bersuara();
        hewan2.bersuara();
    }
}
