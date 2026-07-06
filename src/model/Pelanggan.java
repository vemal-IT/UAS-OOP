/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nogit
 */
public class Pelanggan {
    private String idPelanggan;
    private String nama;
    private String noHp;
    private String alamat;

    public Pelanggan(String id, String nama, String noHp, String alamat) {
        this.idPelanggan = id;
        this.nama = nama;
        this.noHp = bersihkanNoHp(noHp); // Menjamin sanitasi format nomor HP sejak objek diinstansiasi
        this.alamat = alamat;
    }

    /**
     * Fungsi Pengaman Pembersih Nomor HP (String Sanitization).
     * Mengekstrak digit angka murni dan mengonversi format kode negara ke standar lokal.
     * * @param input teks nomor handphone mentah dari UI
     * @return teks nomor handphone bersih berupa digit angka lokal
     */
    private String bersihkanNoHp(String input) {
        if (input == null) {
            return "";
        }
        // Menghapus seluruh karakter non-numerik (spasi, strip, huruf, atau simbol +)
        String bersih = input.replaceAll("[^0-9]", ""); 
        
        // Normalisasi format internasional (62) menjadi format lokal (0)
        if (bersih.startsWith("62")) {
            bersih = "0" + bersih.substring(2); 
        }
        return bersih;
    }

    public String getIdPelanggan() { 
        return idPelanggan; 
    }
    
    public void setIdPelanggan(String idPelanggan) { 
        this.idPelanggan = idPelanggan; 
    }

    public String getNama() { 
        return nama; 
    }
    
    public void setNama(String nama) { 
        this.nama = nama; 
    }

    public String getNoHp() { 
        return noHp; 
    }
    
    public void setNoHp(String noHp) { 
        this.noHp = bersihkanNoHp(noHp); 
    }

    public String getAlamat() { 
        return alamat; 
    }
    
    public void setAlamat(String alamat) { 
        this.alamat = alamat; 
    }

    @Override
    public String toString() {
        // Digunakan untuk representasi teks dinamis yang informatif pada komponen visual Swing
        return this.nama + " (" + this.noHp + ")";
    }
}