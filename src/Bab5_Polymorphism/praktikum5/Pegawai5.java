package Bab5_Polymorphism.praktikum5;

public class Pegawai5 {
    String nama;

    Pegawai5(String nama) {
        this.nama = nama;
    }

    void tampilkanPekerjaan() {
        System.out.println("Pegawai sedang bekerja");
    }

    void tampilkanInfo() {
        System.out.println("Nama: " + nama);
    }
}