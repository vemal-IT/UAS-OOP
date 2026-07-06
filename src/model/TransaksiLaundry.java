/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nogit
 */
public class TransaksiLaundry {
    private String noNota;
    private double beratAtauJumlah;
    private double totalBiaya;
    private String tanggalMasuk;
    private String tanggalSelesai;
    private String statusCucian;     // Alur validasi: 'Antrean', 'Proses', 'Selesai', 'Diambil'
    private String statusPembayaran; // Alur validasi: 'Lunas', 'Belum Lunas'
    
    // PILAR COMPOSITION: Menggabungkan objek model utuh ke dalam arsitektur transaksi
    private Pelanggan pelanggan;
    private PaketLaundry paket;
    private Petugas stafPenerima;    // Histori rekaman staf penerima awal cucian
    private Petugas stafPenyelesai;  // Histori audit trail staf pelunas uang nota (Bisa null di awal)
    
    // SNAPSHOT HISTORI: Mengunci nilai finansial dan logistik saat transaksi terjadi
    private double tarifSnapshot;
    private int sabunTerpakaiSnapshot;
    private int pewangiTerpakaiSnapshot;

    public TransaksiLaundry(String noNota, Pelanggan pelanggan, PaketLaundry paket, double beratAtauJumlah, 
                            double totalBiaya, String tanggalMasuk, String tanggalSelesai, String statusCucian, 
                            String statusPembayaran, Petugas stafPenerima, Petugas stafPenyelesai, 
                            double tarifSnapshot, int sabunTerpakaiSnapshot, int pewangiTerpakaiSnapshot) {
        this.noNota = noNota;
        this.pelanggan = pelanggan;
        this.paket = paket;
        this.beratAtauJumlah = beratAtauJumlah;
        this.totalBiaya = totalBiaya;
        this.tanggalMasuk = tanggalMasuk;
        this.tanggalSelesai = tanggalSelesai;
        this.statusCucian = statusCucian;
        this.statusPembayaran = statusPembayaran;
        this.stafPenerima = stafPenerima;
        this.stafPenyelesai = stafPenyelesai;
        this.tarifSnapshot = tarifSnapshot;
        this.sabunTerpakaiSnapshot = sabunTerpakaiSnapshot;
        this.pewangiTerpakaiSnapshot = pewangiTerpakaiSnapshot;
    }

    public String getNoNota() { 
        return noNota; 
    }
    
    public void setNoNota(String noNota) { 
        this.noNota = noNota; 
    }

    public Pelanggan getPelanggan() { 
        return pelanggan; 
    }
    
    public void setPelanggan(Pelanggan pelanggan) { 
        this.pelanggan = pelanggan; 
    }

    public PaketLaundry getPaket() { 
        return paket; 
    }
    
    public void setPaket(PaketLaundry paket) { 
        this.paket = paket; 
    }

    public double getBeratAtauJumlah() { 
        return beratAtauJumlah; 
    }
    
    public void setBeratAtauJumlah(double beratAtauJumlah) { 
        this.beratAtauJumlah = beratAtauJumlah; 
    }

    public double getTotalBiaya() { 
        return totalBiaya; 
    }
    
    public void setTotalBiaya(double totalBiaya) { 
        this.totalBiaya = totalBiaya; 
    }

    public String getTanggalMasuk() { 
        return tanggalMasuk; 
    }
    
    public void setTanggalMasuk(String tanggalMasuk) { 
        this.tanggalMasuk = tanggalMasuk; 
    }

    public String getTanggalSelesai() { 
        return tanggalSelesai; 
    }
    
    public void setTanggalSelesai(String tanggalSelesai) { 
        this.tanggalSelesai = tanggalSelesai; 
    }

    public String getStatusCucian() { 
        return statusCucian; 
    }
    
    public void setStatusCucian(String statusCucian) { 
        this.statusCucian = statusCucian; 
    }

    public String getStatusPembayaran() { 
        return statusPembayaran; 
    }
    
    public void setStatusPembayaran(String statusPembayaran) { 
        this.statusPembayaran = statusPembayaran; 
    }

    public Petugas getStafPenerima() { 
        return stafPenerima; 
    }
    
    public void setStafPenerima(Petugas stafPenerima) { 
        this.stafPenerima = stafPenerima; 
    }

    public Petugas getStafPenyelesai() { 
        return stafPenyelesai; 
    }
    
    public void setStafPenyelesai(Petugas stafPenyelesai) { 
        this.stafPenyelesai = stafPenyelesai; 
    }

    public double getTarifSnapshot() { 
        return tarifSnapshot; 
    }
    
    public void setTarifSnapshot(double tarifSnapshot) { 
        this.tarifSnapshot = tarifSnapshot; 
    }

    public int getSabunTerpakaiSnapshot() { 
        return sabunTerpakaiSnapshot; 
    }
    
    public void setSabunTerpakaiSnapshot(int sabunTerpakaiSnapshot) { 
        this.sabunTerpakaiSnapshot = sabunTerpakaiSnapshot; 
    }

    public int getPewangiTerpakaiSnapshot() { 
        return pewangiTerpakaiSnapshot; 
    }
    
    public void setPewangiTerpakaiSnapshot(int pewangiTerpakaiSnapshot) { 
        this.pewangiTerpakaiSnapshot = pewangiTerpakaiSnapshot; 
    }
}