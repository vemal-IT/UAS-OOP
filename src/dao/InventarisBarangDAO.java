/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author nogit
 */
import dao.interfaces.IInventarisBarangDAO;
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.InventarisBarang;

public class InventarisBarangDAO implements IInventarisBarangDAO {

    @Override
    public int getStokBarang(String namaBarang) {
        String query = "SELECT jumlah_stok FROM inventaris_barang WHERE nama_barang = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, namaBarang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("jumlah_stok");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error InventarisDAO (Get Stok): " + e.getMessage());
        }
        return 0;
    }

    @Override
    public boolean updateKurangiStok(String namaBarang, int jumlahKurang) {
        String query = "UPDATE inventaris_barang SET jumlah_stok = jumlah_stok - ? WHERE nama_barang = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, jumlahKurang);
            ps.setString(2, namaBarang);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error InventarisDAO (Kurang Stok): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateTambahRestock(String namaBarang, int jumlahTambah) {
        // PERBAIKAN: Gunakan LOWER(nama_barang) = LOWER(?) agar 'Sabun' cocok dengan 'sabun'
        String query = "UPDATE inventaris_barang SET jumlah_stok = jumlah_stok + ? WHERE LOWER(nama_barang) = LOWER(?)";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, jumlahTambah);
            ps.setString(2, namaBarang);
            
            int rowsUpdated = ps.executeUpdate();
            
            // LOG DEBUGGING: Membantu Anda memantau di console NetBeans apakah kueri benar-benar mengenai target
            if (rowsUpdated == 0) {
                System.out.println("[Sistem Peringatan] Gagal Restock! Tidak ada nama barang '" + namaBarang + "' di database.");
            }
            
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println("Error InventarisDAO (Restock): " + e.getMessage());
            return false;
        }
    }

    @Override
    public ArrayList<InventarisBarang> getInventarisStatus() {
        ArrayList<InventarisBarang> list = new ArrayList<>();
        String query = "SELECT id_barang, nama_barang, jumlah_stok FROM inventaris_barang";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new InventarisBarang(
                    rs.getInt("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getInt("jumlah_stok")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error InventarisDAO (Get Status): " + e.getMessage());
        }
        return list;
    }
}