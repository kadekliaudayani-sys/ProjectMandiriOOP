package config;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        Connection conn = Database.getConnection();

        if (conn != null) {
            System.out.println("Koneksi Database Berhasil!");
        } else {
            System.out.println("Koneksi Database Gagal!");
        }
    }
}