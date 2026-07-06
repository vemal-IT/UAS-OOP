/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao.interfaces;

/**
 *
 * @author nogit
 */

import java.util.ArrayList;
import model.Pelanggan;
public interface IPelangganDAO {
    // Memasukkan data pelanggan baru dari kasir
    boolean insertPelanggan(Pelanggan pelanggan);
    
    // Memperbarui biodata pelanggan (Nama, No HP, Alamat)
    boolean updatePelanggan(Pelanggan pelanggan);
    
    // Menghapus data pelanggan dari database (Hanya bisa dilakukan oleh Admin)
    boolean deletePelanggan(int idPelanggan);
    
    // Mengambil seluruh daftar pelanggan untuk dimasukkan ke tabel pencarian kasir
    ArrayList<Pelanggan> getAllPelanggan();
    
    // Edge Case: Memeriksa apakah nomor HP sudah dipakai orang lain saat operasi insert/update
    boolean isNoHpDuplicate(String noHp, int excludeId);
    
    // Edge Case: Memeriksa apakah pelanggan memiliki riwayat transaksi sebelum dihapus oleh Admin
    boolean hasTransactionHistory(int idPelanggan);
}
