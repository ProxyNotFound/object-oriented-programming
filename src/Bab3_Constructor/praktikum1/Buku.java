package Bab3_Constructor.praktikum1;

public class Buku {
    String judul;
    String penulis;

    Buku() {
        judul = "Pemrograman Java";
        penulis = "Tim Pemrograman";
    }

    static void main(String[] args) {
        Buku buku1 = new Buku();
        buku1.tampilkanInfo();
    }

    void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}