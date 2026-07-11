package pkkp.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL_3306 = "jdbc:mysql://localhost:3306/db_pkkp";
    private static final String URL_3308 = "jdbc:mysql://localhost:3308/db_pkkp";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection conn;

    public static Connection getConnection() {
        if (conn == null) {
            try {
                // Mencoba memuat driver baru (MySQL Connector/J 8+)
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                } catch (ClassNotFoundException e) {
                    // Fallback ke driver lama (MySQL Connector/J 5)
                    Class.forName("com.mysql.jdbc.Driver");
                }
                
                // Mencoba port 3306
                try {
                    conn = DriverManager.getConnection(URL_3306, USER, PASSWORD);
                    System.out.println("Koneksi database berhasil di port 3306!");
                } catch (SQLException e1) {
                    // Fallback ke port 3308
                    try {
                        conn = DriverManager.getConnection(URL_3308, USER, PASSWORD);
                        System.out.println("Koneksi database berhasil di port 3308!");
                    } catch (SQLException e2) {
                        System.err.println("Gagal menghubungkan ke database (3306 & 3308): " + e2.getMessage());
                        throw e2; // Lempar exception ke pemanggil
                    }
                }
            } catch (ClassNotFoundException e) {
                System.err.println("Driver JDBC tidak ditemukan: " + e.getMessage());
            } catch (SQLException e) {
                System.err.println("Gagal menghubungkan ke database: " + e.getMessage());
            }
        } else {
            try {
                if (conn.isClosed()) {
                    // Coba hubungkan kembali (coba 3306 dulu baru 3308)
                    try {
                        conn = DriverManager.getConnection(URL_3306, USER, PASSWORD);
                    } catch (SQLException e1) {
                        conn = DriverManager.getConnection(URL_3308, USER, PASSWORD);
                    }
                }
            } catch (SQLException e) {
                System.err.println("Gagal menghubungkan ulang ke database: " + e.getMessage());
            }
        }
        return conn;
    }
}
