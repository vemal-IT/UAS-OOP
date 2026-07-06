/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author nogit
 */
import dao.InventarisBarangDAO;
import dao.interfaces.IInventarisBarangDAO;
import java.util.ArrayList;
import model.InventarisBarang;

public class InventarisController {
    private final IInventarisBarangDAO inventarisDAO;

    public InventarisController() {
        this.inventarisDAO = new InventarisBarangDAO();
    }

    public String prosesRestock(String namaBarang, String strJumlah) {
        // 1. Validasi Defensif (Guard Clauses) - Memastikan input tidak null atau kosong
        if (namaBarang == null || namaBarang.trim().isEmpty()) {
            return "Nama barang tidak boleh kosong!";
        }
        if (strJumlah == null || strJumlah.trim().isEmpty()) {
            return "Jumlah restock tidak boleh kosong!";
        }

        try {
            // 2. Validasi Format dan Nilai Numerik
            int jumlahTambah = Integer.parseInt(strJumlah.trim());
            if (jumlahTambah <= 0) {
                return "Jumlah restock harus berupa angka bulat positif di atas nol!";
            }
            
            // 3. Eksekusi ke Database melalui DAO
            boolean sukses = inventarisDAO.updateTambahRestock(namaBarang, jumlahTambah);
            return sukses ? "SUKSES" : "Gagal memperbarui stok di database.";
            
        } catch (NumberFormatException e) {
            return "Format salah! Masukan jumlah stok harus berupa angka bulat.";
        }
    }

    // BERUBAH: Tetap Type-Safe, mempertahankan keselarasan dengan MainDashboard Anda
    public ArrayList<InventarisBarang> dapatkanStatusStokGlobal() {
        return inventarisDAO.getInventarisStatus();
    }
}