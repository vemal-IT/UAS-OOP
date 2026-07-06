/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author nogit
 */
import dao.interfaces.IPelangganDAO;
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Pelanggan;

public class PelangganDAO implements IPelangganDAO {

    @Override
    public boolean insertPelanggan(Pelanggan pelanggan) {
        String query = "INSERT INTO pelanggan (id_pelanggan, nama, no_hp, alamat) VALUES (?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, pelanggan.getIdPelanggan());
            ps.setString(2, pelanggan.getNama());
            ps.setString(3, pelanggan.getNoHp());
            ps.setString(4, pelanggan.getAlamat());
            ps.executeUpdate();
            return true;
        } catch (java.sql.SQLException e) {
            System.out.println("Error PelangganDAO (Insert): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updatePelanggan(Pelanggan pelanggan) {
        String query = "UPDATE pelanggan SET nama = ?, no_hp = ?, alamat = ? WHERE id_pelanggan = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, pelanggan.getNama());
            ps.setString(2, pelanggan.getNoHp());
            ps.setString(3, pelanggan.getAlamat());
            ps.setString(4, pelanggan.getIdPelanggan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error PelangganDAO (Update): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deletePelanggan(int idPelanggan) {
        String query = "DELETE FROM pelanggan WHERE id_pelanggan = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, idPelanggan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error PelangganDAO (Delete): " + e.getMessage());
            return false;
        }
    }

    @Override
    public ArrayList<Pelanggan> getAllPelanggan() {
        ArrayList<Pelanggan> list = new ArrayList<>();
        String query = "SELECT id_pelanggan, nama, no_hp, alamat FROM pelanggan";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Pelanggan(
                    rs.getString("id_pelanggan"),
                    rs.getString("nama"),
                    rs.getString("no_hp"),
                    rs.getString("alamat")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error PelangganDAO (GetAll): " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean isNoHpDuplicate(String noHp, int excludeId) {
        String query = "SELECT COUNT(*) AS total FROM pelanggan WHERE no_hp = ? AND id_pelanggan != ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, noHp);
            ps.setInt(2, excludeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error PelangganDAO (Check Duplicate): " + e.getMessage());
        }
        return false;
    }
    
    
    public boolean cekIdSudahAda(String id) {
    try {
        String sql = "SELECT id_pelanggan FROM pelanggan WHERE id_pelanggan = ?";
        java.sql.PreparedStatement ps = database.DBConnection.getConnection().prepareStatement(sql);
        ps.setString(1, id);
        java.sql.ResultSet rs = ps.executeQuery();
        return rs.next(); // Mengembalikan true jika ID sudah ada
    } catch (java.sql.SQLException e) {
        return false;
    }
}

    @Override
    public boolean hasTransactionHistory(int idPelanggan) {
        String query = "SELECT COUNT(*) AS total FROM transaksi_laundry WHERE id_pelanggan = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, idPelanggan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error PelangganDAO (Check History): " + e.getMessage());
        }
        return false;
    }
}