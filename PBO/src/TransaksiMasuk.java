public class TransaksiMasuk extends AbstractTransaksi {

    public TransaksiMasuk(int id, String tanggal,
                          String kategori, String deskripsi,
                          int nominal) {
        super(id, tanggal, kategori, deskripsi, nominal);
    }

    @Override
    public int hitungNominal() {
        return nominal; // uang masuk
    }
}
