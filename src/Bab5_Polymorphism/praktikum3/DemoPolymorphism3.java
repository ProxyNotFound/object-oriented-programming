package Bab5_Polymorphism.praktikum3;

import Bab5_Polymorphism.praktikum2.Anjing2;
import Bab5_Polymorphism.praktikum2.Hewan2;
import Bab5_Polymorphism.praktikum2.Kucing2;

public class DemoPolymorphism3 {
    static void main(String[] args) {
        Hewan2 hewan1 = new Kucing2();
        Hewan2 hewan2 = new Anjing2();
        hewan1.bersuara();
        hewan2.bersuara();
    }
}
