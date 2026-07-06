/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

/**
 *
 * @author nogit
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection conn;

    public static Connection getConnection() {
        try {
            // Logika diperbarui: Cek jika null ATAU jika sudah tertutup
            if (conn == null || conn.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/db_laundry_inventaris";
                String user = "root";
                String pass = "adminlaundry";

                // Membuka koneksi baru
                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("Koneksi ke database diperbarui!");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghubungkan ke database: " + e.getMessage());
        }
        return conn;
    }
}