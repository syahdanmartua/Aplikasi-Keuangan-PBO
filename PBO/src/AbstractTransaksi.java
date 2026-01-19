public abstract class AbstractTransaksi {

    protected int id;
    protected String tanggal;
    protected String kategori;
    protected String deskripsi;
    protected int nominal;

    public AbstractTransaksi(int id, String tanggal, String kategori,
                             String deskripsi, int nominal) {
        this.id = id;
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.deskripsi = deskripsi;
        this.nominal = nominal;
    }

    public abstract int hitungNominal();

    public int getId() { return id; }
    public String getTanggal() { return tanggal; }
    public String getKategori() { return kategori; }
    public String getDeskripsi() { return deskripsi; }
}
