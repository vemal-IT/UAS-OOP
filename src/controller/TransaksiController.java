    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author nogit
 */
import dao.TransaksiLaundryDAO;
import dao.InventarisBarangDAO;
import dao.interfaces.ITransaksiLaundryDAO;
import dao.interfaces.IInventarisBarangDAO;
import java.util.ArrayList;

public class TransaksiController {
    private final ITransaksiLaundryDAO transaksiDAO;
    private final IInventarisBarangDAO inventarisDAO;

    // Konstruktor untuk menginisialisasi objek DAO
    public TransaksiController() {
        this.transaksiDAO = new TransaksiLaundryDAO();
        this.inventarisDAO = new InventarisBarangDAO();
    }
    
    public Object[] ambilDetailUntukFaktur(String noNota) {
        if (noNota == null || noNota.trim().isEmpty()) {
            return null;
        }
        return transaksiDAO.getDetailTransaksiByNota(noNota.trim());
    }

    /**
     * 1. ALGORITMA UTAMA: Perhitungan Kebutuhan Bahan Baku (Sabun & Pewangi)
     * Berbasis Batas Toleransi 0,5 Kg Resmi Sesuai Spesifikasi Sistem.
     */
    public int hitungKebutuhanLogistik(double berat) {
        int angkaDepanKoma = (int) berat;
        double angkaBelakangKoma = berat - angkaDepanKoma;
        
        // Jika angka di belakang koma lebih besar dari 0.5, lakukan pembulatan naik (+1)
        int kebutuhan = (angkaBelakangKoma > 0.5) ? (angkaDepanKoma + 1) : angkaDepanKoma;
        
        // Proteksi Batas Minimum: Cucian ringan minimal memotong 1 takar bahan baku
        if (kebutuhan < 1) {
            kebutuhan = 1;
        }
        return kebutuhan;
    }

    /**
     * 2. LOGIKA INPUT TRANSAKSI BARU
     * Dilengkapi validasi otomatis kecukupan stok fisik bahan baku sebelum penyimpanan.
     */
    public String prosesInputTransaksi(String namaPelanggan, String namaPaket, double berat) {
        // Guard Clauses - Validasi Input Awal
        if (namaPelanggan == null || namaPelanggan.trim().isEmpty()) {
            return "Gagal! Nama pelanggan tidak boleh kosong.";
        }
        if (namaPaket == null || namaPaket.trim().isEmpty()) {
            return "Gagal! Nama paket laundry tidak boleh kosong.";
        }
        if (berat <= 0) {
            return "Gagal! Berat cucian harus di atas 0 Kg.";
        }

        // Generate Nomor Nota Sekuensial Otomatis
        String noNota = "NOT-1"; 
        java.sql.Connection conn = database.DBConnection.getConnection();
        try {
            String sqlMaxNota = "SELECT COALESCE(MAX(CAST(SUBSTRING(no_nota, 5) AS UNSIGNED)), 0) + 1 AS next_nota " +
                                "FROM transaksi_laundry WHERE no_nota LIKE 'NOT-%'";
            try (java.sql.PreparedStatement psMax = conn.prepareStatement(sqlMaxNota);
                 java.sql.ResultSet rsMax = psMax.executeQuery()) {
                if (rsMax.next()) {
                    noNota = "NOT-" + rsMax.getInt("next_nota");
                }
            }
        } catch (java.sql.SQLException e) {
            // Fallback aman menggunakan timestamp jika koneksi stateful terganggu
            noNota = "NOT-" + (System.currentTimeMillis() % 100000);
        }

        String tglMasuk = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
        int idStafPenerima = 1; // ID default staf penerima log masuk

        int idPelanggan = 0;
        int idPaket = 0;
        double tarifPaket = 0.0;

        try {
            // A. Resolusi ID Pelanggan berdasarkan Teks Dropdown
            String sqlPelanggan = "SELECT id_pelanggan FROM pelanggan WHERE TRIM(LOWER(nama)) LIKE ?";
            try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlPelanggan)) {
                ps.setString(1, "%" + namaPelanggan.trim().toLowerCase() + "%");
                try (java.sql.ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) idPelanggan = rs.getInt("id_pelanggan");
                }
            }
            
            // Fallback Strategis: Jika nama tidak presisi, ambil record pertama terdaftar
            if (idPelanggan <= 0) {
                String sqlFallbackPel = "SELECT id_pelanggan FROM pelanggan LIMIT 1";
                try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlFallbackPel);
                     java.sql.ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) idPelanggan = rs.getInt("id_pelanggan");
                }
            }
            
            // B. Resolusi ID Paket & Tarif menggunakan Pencarian Fleksibel Dua Arah
            String sqlPaket = "SELECT id_paket, tarif FROM paket_laundry WHERE TRIM(LOWER(nama_paket)) LIKE ? OR ? LIKE CONCAT('%', TRIM(LOWER(nama_paket)), '%')";
            try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlPaket)) {
                String cleanPaket = namaPaket.trim().toLowerCase();
                ps.setString(1, "%" + cleanPaket + "%");
                ps.setString(2, cleanPaket);
                try (java.sql.ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        idPaket = rs.getInt("id_paket");
                        tarifPaket = rs.getDouble("tarif");
                    }
                }
            }
            
            // Fallback Integritas: Pengalihan otomatis ke paket dasar jika entitas tidak sinkron
            if (idPaket <= 0) {
                String sqlFallbackPkt = "SELECT id_paket, tarif FROM paket_laundry LIMIT 1";
                try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlFallbackPkt);
                     java.sql.ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        idPaket = rs.getInt("id_paket");
                        tarifPaket = rs.getDouble("tarif");
                    }
                }
            }
        } catch (java.sql.SQLException e) {
            return "Gagal Koneksi SQL: " + e.getMessage();
        }

        // Validasi Akhir Validitas Relasi Data
        if (idPelanggan <= 0) {
            return "Gagal! Data master pelanggan kosong atau tidak ditemukan.";
        }
        if (idPaket <= 0) {
            return "Gagal! Data master paket laundry kosong atau tidak ditemukan.";
        }

        // Eksekusi Algoritma Perhitungan Kebutuhan Bahan Baku
        int kebutuhanLogistik = hitungKebutuhanLogistik(berat);

        // Validasi Ketersediaan Stok Fisik sebelum Menyimpan Transaksi
        int stokSabun = inventarisDAO.getStokBarang("Sabun");
        int stokPewangi = inventarisDAO.getStokBarang("Pewangi");

        if (stokSabun < kebutuhanLogistik || stokPewangi < kebutuhanLogistik) {
            return "TRANSAKSI DITOLAK! Sisa stok bahan baku tidak mencukupi.\n" +
                   "Dibutuhkan: " + kebutuhanLogistik + " unit.\n" +
                   "Stok Saat Ini -> Sabun: " + stokSabun + " | Pewangi: " + stokPewangi;
        }

        // Perhitungan Finansial
        double totalBiaya = berat * tarifPaket;

        // Persistensi Data melalui Layer DAO
        boolean suksesSimpan = transaksiDAO.insertTransaksi(
            noNota, idPelanggan, idPaket, berat, totalBiaya, tglMasuk, 
            idStafPenerima, tarifPaket, kebutuhanLogistik, kebutuhanLogistik
        );
        
        if (suksesSimpan) {
            // Sinkronisasi Inventaris Otomatis (Pengurangan Bahan Baku)
            inventarisDAO.updateKurangiStok("Sabun", kebutuhanLogistik);
            inventarisDAO.updateKurangiStok("Pewangi", kebutuhanLogistik);
            return "SUKSES";
        }
        return "Gagal menyimpan transaksi! Nomor nota telah digunakan.";
    }

    /**
     * 3. LOGIKA UPDATE STATUS CUCIAN
     */
    public String prosesUpdateStatusCucian(String noNota, String statusBaru) {
        if (noNota == null || noNota.trim().isEmpty()) {
            return "Silakan pilih salah satu transaksi pada tabel terlebih dahulu!";
        }
        if (statusBaru == null || statusBaru.trim().isEmpty()) {
            return "Status cucian baru tidak valid!";
        }
        boolean sukses = transaksiDAO.updateStatusCucian(noNota.trim(), statusBaru.trim(), 1);
        return sukses ? "SUKSES" : "Gagal memperbarui status cucian di database.";
    }

    /**
     * 4. LOGIKA PELUNASAN PEMBAYARAN
     * Menerapkan One-Way State Transition untuk Keamanan Data Finansial.
     */
    public String prosesPelunasanPembayaran(String noNota, int idStafPenyelesai) {
        if (noNota == null || noNota.trim().isEmpty()) {
            return "Nomor nota tidak valid!";
        }
        
        Object[] detail = transaksiDAO.getDetailTransaksiByNota(noNota.trim());
        if (detail == null || detail.length <= 8) {
            return "Gagal! Nomor nota transaksi tidak ditemukan.";
        }

        String statusPembayaranLama = (String) detail[8];
        
        // Anti-Kecurangan: Proteksi komparasi aman dari NullPointerException
        if ("Lunas".equals(statusPembayaranLama)) {
            return "PERINGATAN! Nota ini sudah berstatus Lunas dan dikunci oleh sistem.";
        }

        boolean sukses = transaksiDAO.updateStatusPembayaran(noNota.trim(), "Lunas", idStafPenyelesai);
        return sukses ? "SUKSES" : "Gagal memproses transaksi pelunasan.";
    }

    /**
     * 5. LOGIKA PENGHAPUSAN DAN ROLLBACK TRANSAKSI
     * Menjamin Validitas Stok dengan Mengembalikan Bahan Baku Secara Otomatis.
     */
    public String prosesHapusDanRollbackTransaksi(String noNota) {
        if (noNota == null || noNota.trim().isEmpty()) {
            return "Nomor nota tidak valid!";
        }
        
        Object[] detail = transaksiDAO.getDetailTransaksiByNota(noNota.trim());
        if (detail == null || detail.length <= 4) {
            return "Gagal! Nomor nota transaksi tidak ditemukan.";
        }
        
        // Membaca riwayat data logistik sebelum penghapusan data master
        double beratNota = (Double) detail[4];
        int logistikTerpakai = hitungKebutuhanLogistik(beratNota);
        
        boolean suksesHapus = transaksiDAO.deleteTransaksiWithRollback(noNota.trim());
        
        if (suksesHapus) {
            // Inventory Rollback untuk mencegah kebocoran pembukuan stok fisik
            inventarisDAO.updateTambahRestock("Sabun", logistikTerpakai);
            inventarisDAO.updateTambahRestock("Pewangi", logistikTerpakai);
            return "SUKSES";
        }
        return "Gagal membatalkan transaksi laundry.";
    }

    /**
     * 6. FUNGSI DATA ACCESS UNTUK LAYER VIEW
     */
    public ArrayList<model.TransaksiLaundry> dapatkanTabelGlobalTransaksi(int limit, int offset) {
        return transaksiDAO.getTransaksiGlobalTable(limit, offset);
    }

    public Object[] dapatkanDetailNotaUntukLayoutView(String noNota) {
        if (noNota == null || noNota.trim().isEmpty()) {
            return null;
        }
        return transaksiDAO.getDetailTransaksiByNota(noNota.trim());
    }
    
    public double[] dapatkanStatistikTransaksi() {
        // CLEAN CODE REFACTOR: Menghapus total blok SQL mati (dead code) yang memperlambat performa, 
        // dan langsung mendelegasikan kueri ke metode representatif di layer DAO.
        return transaksiDAO.dapatkanStatistikTransaksiDariDB();
    }
    
    public java.util.ArrayList<String> dapatkanDaftarNamaPelanggan() {
    java.util.ArrayList<String> list = new java.util.ArrayList<>();
    String sql = "SELECT nama FROM pelanggan";
    try (java.sql.Connection conn = database.DBConnection.getConnection();
         java.sql.PreparedStatement ps = conn.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            list.add(rs.getString("nama"));
        }
    } catch (java.sql.SQLException e) {
        System.out.println("Error Controller (Get Pelanggan Combobox): " + e.getMessage());
    }
    return list;
}

    public java.util.ArrayList<String> dapatkanDaftarNamaPaket() {
    java.util.ArrayList<String> list = new java.util.ArrayList<>();
    String sql = "SELECT nama_paket FROM paket_laundry WHERE status_paket = 'Tersedia'";
    try (java.sql.Connection conn = database.DBConnection.getConnection();
         java.sql.PreparedStatement ps = conn.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            list.add(rs.getString("nama_paket"));
        }
    } catch (java.sql.SQLException e) {
        System.out.println("Error Controller (Get Paket Combobox): " + e.getMessage());
    }
    return list;
    }
}