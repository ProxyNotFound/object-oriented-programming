package Bab11_MultiForm.tugas;

public record Petugas(int id, String username, String namaLengkap, String peran) {

    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(peran);
    }
}
