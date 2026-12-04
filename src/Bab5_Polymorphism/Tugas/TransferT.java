package Bab5_Polymorphism.tugas;

public class TransferT extends PembayaranT {

    public TransferT(String namaPelanggan, double jumlahPembayaran) {
        super(namaPelanggan, jumlahPembayaran);
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran dilakukan melalui transfer bank.");
    }
}
