package Bab9_Swing.tugas;

public abstract class Koleksi implements DapatDicari {
    private final String kode;
    private final String judul;
    private boolean dipinjam;

    public Koleksi(String kode, String judul) {
        this.kode = kode;
        this.judul = judul;
        this.dipinjam = false;
    }

    public String getKode() {
        return kode;
    }

    public String getJudul() {
        return judul;
    }

    public boolean isDipinjam() {
        return dipinjam;
    }

    public void pinjam() {
        dipinjam = true;
    }

    public void kembalikan() {
        dipinjam = false;
    }

    public abstract String getJenis();

    @Override
    public boolean cocok(String kataKunci) {
        return judul.toLowerCase().contains(
                kataKunci.toLowerCase());
    }
}