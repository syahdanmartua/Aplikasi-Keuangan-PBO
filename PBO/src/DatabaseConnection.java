import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {


    private static final String URL =
            "jdbc:mysql://localhost:3306/apkkeuangan?useSSL=false&serverTimezone=UTC";
    // Kalau mau konek ke laptop yang lain IP harus di ganti dari CMD

    // kalau mau menambah passwoord bisa aja
    private static final String USER = "root";
    private static final String PASS = ""; // kosong

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println(" Koneksi database BERHASIL");
            return conn;
        } catch (SQLException e) {
            System.out.println(" Koneksi database GAGAL: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        getConnection(); // test cepat
    }
}
