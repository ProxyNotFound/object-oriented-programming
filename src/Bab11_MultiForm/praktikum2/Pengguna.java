package Bab11_MultiForm.praktikum2;

public record Pengguna(int id, String username, String namaLengkap, String peran) {

    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(peran);
    }
}
