/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author nogit
 */
import dao.PelangganDAO;
import dao.interfaces.IPelangganDAO;
import java.util.ArrayList;
import model.Pelanggan;

public class PelangganController {
    private final IPelangganDAO pelangganDAO;

    public PelangganController() {
        this.pelangganDAO = new PelangganDAO();
    }

    public String prosesTambahPelanggan(String id, String nama, String noHp, String alamat) {
    // 1. Validasi Defensif (Termasuk cek ID)
    if (id == null || id.trim().isEmpty() || 
        nama == null || nama.trim().isEmpty() || 
        noHp == null || noHp.trim().isEmpty() || 
        alamat == null || alamat.trim().isEmpty()) {
        return "Semua data (termasuk ID) wajib diisi!";
    }
        
        // 2. Membuat objek model dengan penamaan domain bisnis yang tepat (Laundry)
        Pelanggan pelangganDummy = new Pelanggan(id, nama, noHp, alamat);
        
        // Edge Case: Validasi keunikan nomor HP
        if (pelangganDAO.isNoHpDuplicate(pelangganDummy.getNoHp(), 0)) {
            return "Gagal! Nomor HP tersebut sudah terdaftar atas nama pelanggan lain.";
        }

        boolean sukses = pelangganDAO.insertPelanggan(pelangganDummy);
        return sukses ? "SUKSES" : "Gagal menyimpan data pelanggan ke database.";
    }

    public String prosesUpdatePelanggan(int idPelanggan, String nama, String noHp, String alamat) {
        // 1. Validasi Defensif (Guard Clauses) dengan Null-Safety
        if (nama == null || nama.trim().isEmpty() || 
            noHp == null || noHp.trim().isEmpty() || 
            alamat == null || alamat.trim().isEmpty()) {
            return "Data perubahan pelanggan tidak boleh kosong!";
        }
        
        // 2. Menggunakan penamaan objek domain pelanggan yang bersih
        Pelanggan pelangganUpdate = new Pelanggan(String.valueOf(idPelanggan), nama, noHp, alamat);
        
        // Edge Case: Memastikan nomor HP baru tidak bentrok dengan milik orang lain saat edit data
        if (pelangganDAO.isNoHpDuplicate(pelangganUpdate.getNoHp(), idPelanggan)) {
            return "Gagal memperbarui! Nomor HP sudah digunakan oleh pelanggan lain.";
        }

        boolean sukses = pelangganDAO.updatePelanggan(pelangganUpdate);
        return sukses ? "SUKSES" : "Gagal memperbarui data pelanggan.";
    }

    public String prosesHapusPelanggan(int idPelanggan) {
        // Edge Case: Hadang penghapusan jika pelanggan memiliki rekam jejak nota di toko
        if (pelangganDAO.hasTransactionHistory(idPelanggan)) {
            return "Data tidak dapat dihapus karena pelanggan ini memiliki riwayat transaksi aktif. Hubungi Admin.";
        }
        
        boolean sukses = pelangganDAO.deletePelanggan(idPelanggan);
        return sukses ? "SUKSES" : "Gagal menghapus data pelanggan.";
    }

    // Tetap Type-Safe dan mempertahankan keselarasan arsitektur OOP
    public ArrayList<Pelanggan> dapatkanDaftarPelanggan() {
        return pelangganDAO.getAllPelanggan();
    }
}