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
import model.InventarisBarang;
public interface IInventarisBarangDAO {
   int getStokBarang(String namaBarang);
    boolean updateKurangiStok(String namaBarang, int jumlahKurang);
    boolean updateTambahRestock(String namaBarang, int jumlahTambah);
    
    // BERUBAH: Mengembalikan list objek model, bukan array acak
    ArrayList<InventarisBarang> getInventarisStatus();
}
