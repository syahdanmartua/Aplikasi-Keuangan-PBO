    import javax.swing.*;

    public class MainKeuangan {
        public static void main(String[] args) {
            SwingUtilities.invokeLater(FormTransaksi::new);
        }
//        FormTransaksi → PengelolaTransaksi
//        DataTransaksiFrame → PengelolaTransaksi
//        PengelolaTransaksi → Transaksi
//        PengelolaTransaksi → DatabaseConnection
//        MainKeuangan → FormTransaksi

    }
