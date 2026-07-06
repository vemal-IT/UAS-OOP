/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nogit
 */
public class PaketLaundry {
    private int idPaket;
    private String namaPaket;
    private double tarif;
    private String satuan;       // Representasi basis satuan biaya (contoh: "Kg" atau "Pcs")
    private int estimasiHari;
    private String statusPaket;  // Keterangan status ketersediaan layanan (contoh: "Tersedia" atau "Tidak Tersedia")

    public PaketLaundry(int idPaket, String namaPaket, double tarif, String satuan, int estimasiHari, String statusPaket) {
        this.idPaket = idPaket;
        this.namaPaket = namaPaket;
        this.tarif = tarif;
        this.satuan = satuan;
        this.estimasiHari = estimasiHari;
        this.statusPaket = statusPaket;
    }

    public int getIdPaket() { 
        return idPaket; 
    }
    
    public void setIdPaket(int idPaket) { 
        this.idPaket = idPaket; 
    }

    public String getNamaPaket() { 
        return namaPaket; 
    }
    
    public void setNamaPaket(String namaPaket) { 
        this.namaPaket = namaPaket; 
    }

    public double getTarif() { 
        return tarif; 
    }
    
    public void setTarif(double tarif) { 
        this.tarif = tarif; 
    }

    public String getSatuan() { 
        return satuan; 
    }
    
    public void setSatuan(String satuan) { 
        this.satuan = satuan; 
    }

    public int getEstimasiHari() { 
        return estimasiHari; 
    }
    
    public void setEstimasiHari(int estimasiHari) { 
        this.estimasiHari = estimasiHari; 
    }

    public String getStatusPaket() { 
        return statusPaket; 
    }
    
    public void setStatusPaket(String statusPaket) { 
        this.statusPaket = statusPaket; 
    }

    @Override
    public String toString() {
        // Mengembalikan nama paket untuk kebutuhan rendering dinamis otomatis pada komponen UI JComboBox Swing
        return this.namaPaket;
    }
}