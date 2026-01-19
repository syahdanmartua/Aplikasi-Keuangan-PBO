import java.sql.*;
import java.util.ArrayList;

public class PengelolaTransaksi {

    public void tambahTransaksi(Transaksi t) {
        String sql = "INSERT INTO transaksi (id_transaksi, tanggal, kategori, deskripsi, nominal) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, t.getId());
            ps.setString(2, t.getTanggal());
            ps.setString(3, t.getKategori());
            ps.setString(4, t.getDeskripsi());
            ps.setInt(5, t.getNominal());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal simpan: " + e.getMessage());
        }
    }

    public ArrayList<Transaksi> getSemuaTransaksi() {
        ArrayList<Transaksi> list = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT * FROM transaksi")) {

            while (r.next()) {
                list.add(new Transaksi(
                        r.getInt("id_transaksi"),
                        r.getString("tanggal"),
                        r.getString("kategori"),
                        r.getString("deskripsi"),
                        r.getInt("nominal")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error load data: " + e.getMessage());
        }
        return list;
    }
}
