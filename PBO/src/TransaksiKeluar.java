public class TransaksiKeluar extends AbstractTransaksi {

    public TransaksiKeluar(int id, String tanggal,
                           String kategori, String deskripsi,
                           int nominal) {
        super(id, tanggal, kategori, deskripsi, nominal);
    }

    @Override
    public int hitungNominal() {
        return -nominal; // uang keluar
    }
}
