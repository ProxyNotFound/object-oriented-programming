package Bab6_AccessModifier.praktikum6;

public class Produk76 {
    private final String nama;
    private final double harga;

    public Produk76(String nama, double harga) {
        this.nama = nama;
        if (harga >= 0) {
            this.harga = harga;
        } else {
            this.harga = 0;
        }
    }

    public void tampilkanInfo() {
        System.out.println("Nama produk: " + nama);
        System.out.println("Harga: Rp" + harga);
    }
}
