/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author nogit
 */
import dao.interfaces.IUserDAO;
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Petugas;

public class UserDAO implements IUserDAO {

    @Override
    public String loginPusat(String username, String hashedPassword) {
        // Log pelacakan penting untuk mempermudah verifikasi kecocokan nilai hash saat presentasi
        System.out.println("Debugging Login: User=" + username + " Hash=" + hashedPassword);
        
        String query = "SELECT role FROM users WHERE username = ? AND password = ? AND status_aktif = 'Aktif'";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, hashedPassword);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role"); // Mengembalikan "Admin" atau "Petugas"
                }
            }
        } catch (SQLException e) {
            System.out.println("Error UserDAO (Login): " + e.getMessage());
        }
        return "GAGAL";
    }
    
    @Override
    public boolean updateAdmin(String username, String password) {
        // Mengubah kredensial username dan password sekaligus dengan mengunci baris peran Admin
        String query = "UPDATE users SET username = ?, password = ? WHERE role = 'Admin'";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, password); // Menerima string password yang sudah di-hash dari Controller
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error UserDAO (Update Admin): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean registerPetugas(Petugas petugas) {
        String query = "INSERT INTO users (username, password, role, status_aktif, id_card, nama, no_hp) "
                     + "VALUES (?, ?, 'Petugas', 'Aktif', ?, ?, ?)";
                     
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, petugas.getUsername());
            ps.setString(2, petugas.getPassword());
            ps.setString(3, petugas.getIdCard());
            ps.setString(4, petugas.getNama());
            ps.setString(5, petugas.getNoHp());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error UserDAO (Register): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updatePetugas(String idUser, String nama, String noHp, String status) {
        try {
            String sql = "UPDATE users SET nama = ?, no_hp = ?, status_aktif = ? WHERE id_user = ?";
            java.sql.PreparedStatement ps = database.DBConnection.getConnection().prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, noHp);
            ps.setString(3, status);
            ps.setString(4, String.valueOf(idUser)); // Di-set sebagai String
            
            return ps.executeUpdate() > 0;
        } catch (java.sql.SQLException e) {
            System.err.println("Error UserDAO (UpdatePetugas): " + e.getMessage());
        }
        return false;
    }
    

    @Override
    public boolean delete(String idUser) {
        try {
            String sql = "DELETE FROM users WHERE id_user = ?";
            java.sql.PreparedStatement ps = database.DBConnection.getConnection().prepareStatement(sql);
            ps.setString(1, String.valueOf(idUser));
            
            return ps.executeUpdate() > 0;
        } catch (java.sql.SQLException e) {
            System.err.println("Error UserDAO (Delete): " + e.getMessage());
        }
        return false;
    }

    @Override
    public ArrayList<Object[]> getAllPetugasData() {
        ArrayList<Object[]> list = new ArrayList<>();
        String query = "SELECT id_user, id_card, nama, no_hp, username, password, status_aktif FROM users WHERE role = 'Petugas'";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("id_user"),
                    rs.getString("id_card"),
                    rs.getString("nama"),
                    rs.getString("no_hp"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("status_aktif")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error UserDAO (Get All Petugas): " + e.getMessage());
        }
        return list;
    }   
}