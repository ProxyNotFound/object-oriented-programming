package Bab8_Interface.praktikum3;

public class Foto implements Cetak {
    private final String nama;

    public Foto(String nama) {
        this.nama = nama;
    }

    @Override
    public void cetak() {
        System.out.println("Mencetak foto: " + nama);
    }
}

