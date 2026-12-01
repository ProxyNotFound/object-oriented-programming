package Bab3_Constructor.praktikum2;

public class Mahasiswa {
    String nim;
    String nama;
    int semester;

    Mahasiswa(String nim, String nama, int semester) {
        this.nim = nim;
        this.nama = nama;
        this.semester = semester;
    }

    static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("22123456", "Andi", 3);
        mhs1.tampilkanInfo();
    }

    void tampilkanInfo() {
        System.out.println("NIM : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Semester : " + semester);
    }
} 