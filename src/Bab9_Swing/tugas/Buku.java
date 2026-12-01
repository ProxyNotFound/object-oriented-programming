package Bab9_Swing.tugas;

public class Buku extends Koleksi {
    private final String penulis;

    public Buku(String kode, String judul, String penulis) {
        super(kode, judul);
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    @Override
    public String getJenis() {
        return "Buku";
    }
}