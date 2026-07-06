/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author nogit
 */
import dao.UserDAO;
import dao.interfaces.IUserDAO;
import java.util.ArrayList;
import model.Petugas;

public class UserController {
    private final IUserDAO userDAO;

    public UserController() {
        this.userDAO = new UserDAO();
    }

    /**
     * Fungsi Pengaman: Mengubah password menjadi hash SHA-256 (64 Karakter)
     * Menggunakan encoding UTF-8 untuk menjamin konsistensi nilai hash lintas platform database.
     */
    public String hashPassword(String password) {
        if (password == null) {
            return "";
        }
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes("UTF-8")); 
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            System.out.println("Error Hashing: " + e.getMessage());
            return "";
        }
    }

    public String prosesLogin(String username, String password) {
        // Guard Clauses - Validasi Kebocoran Input Kosong atau Null
        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            return "KOSONG";
        }
        String hashedPassword = hashPassword(password);
        return userDAO.loginPusat(username, hashedPassword); // Mengembalikan "Admin", "Petugas", atau "GAGAL"
    }
    
    public String prosesUpdateAdmin(String username, String password) {
        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            return "Username atau Password baru tidak boleh kosong!";
        }
        String hashedPassword = hashPassword(password);
        boolean sukses = userDAO.updateAdmin(username, hashedPassword);
        return sukses ? "SUKSES" : "Gagal mengupdate akun admin.";
    }

    public String prosesRegisterPetugas(String idCard, String nama, String noHp, String username, String password) {
        // Validasi Komprehensif Seluruh Kolom Pendaftaran Petugas
        if (idCard == null || idCard.trim().isEmpty() || 
            nama == null || nama.trim().isEmpty() || 
            noHp == null || noHp.trim().isEmpty() || 
            username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return "Semua kolom pendaftaran petugas wajib diisi!";
        }
        
        String hashedPassword = hashPassword(password);
        Petugas petugasBaru = new Petugas(0, idCard, nama, noHp, username, hashedPassword, "Aktif");
        
        boolean sukses = userDAO.registerPetugas(petugasBaru);
        return sukses ? "SUKSES" : "Gagal mendaftarkan petugas. Username mungkin sudah digunakan.";
    }

    public String prosesUpdatePetugas(String idUser, String nama, String noHp, String status) {
        if (nama == null || nama.trim().isEmpty() || noHp == null || noHp.trim().isEmpty()) {
            return "Nama atau No HP tidak boleh kosong!";
        }
        
        // Memastikan status memiliki nilai fallback aman jika kosong
        String statusAktif = (status == null || status.trim().isEmpty()) ? "Aktif" : status.trim();
        
        boolean sukses = userDAO.updatePetugas(idUser, nama, noHp, statusAktif);
        return sukses ? "SUKSES" : "Gagal update petugas.";
    }
    
    public String prosesHapusPetugas(String idUser) {
        
        boolean sukses = userDAO.delete(idUser); // Pastikan DAO juga menerima String
        return sukses ? "SUKSES" : "Gagal menghapus.";
    }

    /**
     * Mempertahankan pengembalian data struktur primitif kolektif Object[] 
     * untuk menjaga kestabilan binding JTable pada layer View JFrames Anda.
     */
    public ArrayList<Object[]> dapatkanSemuaPetugas() {
        return userDAO.getAllPetugasData();
    }
}