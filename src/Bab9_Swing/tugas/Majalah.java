package Bab9_Swing.tugas;

public class Majalah extends Koleksi {
    private final String edisi;

    public Majalah(String kode, String judul, String edisi) {
        super(kode, judul);
        this.edisi = edisi;
    }

    public String getEdisi() {
        return edisi;
    }

    @Override
    public String getJenis() {
        return "Majalah";
    }
}