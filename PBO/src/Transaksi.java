public class Transaksi extends AbstractTransaksi {

    public Transaksi(int id, String tanggal, String kategori,
                     String deskripsi, int nominal) {
        super(id, tanggal, kategori, deskripsi, nominal);
    }

    @Override
    public int hitungNominal() {
        return nominal;
    }

    public int getNominal() {
        return nominal;
    }
}
