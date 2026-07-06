/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nogit
 */
public class InventarisBarang {
    private int idBarang;
    private String namaBarang;
    private int jumlahStok;

    public InventarisBarang(int idBarang, String namaBarang, int jumlahStok) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        setJumlahStok(jumlahStok);
    }

    public int getIdBarang() { 
        return idBarang; 
    }
    
    public void setIdBarang(int idBarang) { 
        this.idBarang = idBarang; 
    }

    public String getNamaBarang() { 
        return namaBarang; 
    }
    
    public void setNamaBarang(String namaBarang) {
        if (namaBarang == null || namaBarang.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama barang tidak boleh kosong!");
        }
        this.namaBarang = namaBarang.trim();
    }

    public int getJumlahStok() { 
        return jumlahStok; 
    }
    
    public void setJumlahStok(int jumlahStok) {
        if (jumlahStok < 0) {
            throw new IllegalArgumentException("Jumlah stok tidak boleh negatif!");
        }
        this.jumlahStok = jumlahStok;
    }

    @Override
    public String toString() {
        // Mengembalikan nama barang untuk kebutuhan rendering dinamis otomatis pada komponen UI Swing
        return this.namaBarang;
    }
}