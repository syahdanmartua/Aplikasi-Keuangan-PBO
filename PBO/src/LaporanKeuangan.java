import java.util.ArrayList;

public class LaporanKeuangan {

    public void tampilkanLaporan(ArrayList<Transaksi> data) {
        int total = 0;

        System.out.println("\n=== LAPORAN KEUANGAN ===");
        for (Transaksi t : data) {
            System.out.println(
                    t.getTanggal() + " | " +
                            t.getKategori() + " | " +
                            t.getDeskripsi() + " | Rp" +
                            t.getNominal()
            );
            total += t.getNominal();
        }

        System.out.println("-----------------------");
        System.out.println("Total Nominal : Rp" + total);
    }
    
}