package Bab6_AccessModifier.praktikum6;

import java.util.Scanner;

public class DemoProduk76 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nama produk: ");
        String nama = input.nextLine();
        System.out.print("Masukkan harga produk: ");
        double harga = input.nextDouble();
        Produk76 produk = new Produk76(nama, harga);
        System.out.println("\n=== INFORMASI PRODUK ===");
        produk.tampilkanInfo();
        input.close();
    }
}
