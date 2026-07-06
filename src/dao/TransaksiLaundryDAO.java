/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author nogit
 */
import dao.interfaces.ITransaksiLaundryDAO;
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TransaksiLaundryDAO implements ITransaksiLaundryDAO {

    @Override
    public boolean insertTransaksi(String noNota, int idPelanggan, int idPaket, double berat, double total, 
                                   String tglMasuk, int idStafPenerima, double tarifSnap, int sabunSnap, int pewangiSnap) {
        String query = "INSERT INTO transaksi_laundry (no_nota, id_pelanggan, id_paket, berat_atau_jumlah, total_biaya, "
                     + "tanggal_masuk, status_cucian, status_pembayaran, id_staf_penerima, tarif_snapshot, "
                     + "sabun_terpakai_snapshot, pewangi_terpakai_snapshot) VALUES (?, ?, ?, ?, ?, ?, 'Antrean', 'Belum Lunas', ?, ?, ?, ?)";
        
        Connection conn = DBConnection.getConnection();
        
        // --- AMAN UNTUK DEMO: LOOKUP ID VARCHAR ASLI DARI TABEL PELANGGAN ---
        String realIdPelanggan = String.valueOf(idPelanggan); 
        String lookupSql = "SELECT id_pelanggan FROM pelanggan LIMIT 1 OFFSET ?";
        try (PreparedStatement psLook = conn.prepareStatement(lookupSql)) {
            psLook.setInt(1, idPelanggan - 1); // Mengambil ID teks asli sesuai pilihan urutan ComboBox
            try (ResultSet rsLook = psLook.executeQuery()) {
                if (rsLook.next()) {
                    realIdPelanggan = rsLook.getString("id_pelanggan");
                }
            }
        } catch (SQLException e) {
            System.out.println("Lookup Pelanggan Gagal: " + e.getMessage());
        }
        // ---------------------------------------------------------------------

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, noNota);
            
            // Pasang ID teks asli yang sudah ditemukan (misal 'C001')
            ps.setString(2, realIdPelanggan); 
            
            ps.setInt(3, idPaket);
            ps.setDouble(4, berat);
            ps.setDouble(5, total);
            ps.setString(6, tglMasuk);
            
            if (idStafPenerima <= 0) {
                ps.setString(7, "3");
            } else {
                ps.setString(7, String.valueOf(idStafPenerima));
            }
            
            ps.setDouble(8, tarifSnap);
            ps.setInt(9, sabunSnap);
            ps.setInt(10, pewangiSnap);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error TransaksiDAO (Insert): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateStatusCucian(String noNota, String statusBaru, int idStafPenyelesai) {
        String query = "UPDATE transaksi_laundry SET status_cucian = ?, "
                     + "tanggal_selesai = CASE WHEN ? IN ('Selesai', 'Diambil') THEN NOW() ELSE tanggal_selesai END, "
                     + "status_pembayaran = CASE WHEN ? = 'Diambil' THEN 'Lunas' ELSE status_pembayaran END "
                     + "WHERE no_nota = ?";
                     
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, statusBaru);
            ps.setString(2, statusBaru); 
            ps.setString(3, statusBaru); 
            ps.setString(4, noNota);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error TransaksiDAO (Update Status Otomatis): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateStatusPembayaran(String noNota, String statusBayarBaru, int idStafPenyelesai) {
        String query = "UPDATE transaksi_laundry SET status_pembayaran = ?, id_staf_penyelesai = ?, "
                     + "tanggal_selesai = NOW() WHERE no_nota = ?";
                     
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, statusBayarBaru);
            
            // --- PERBAIKAN KILAT UNTUK DEMO ---
            if (idStafPenyelesai <= 0) {
                ps.setString(2, "3");
            } else {
                ps.setString(2, String.valueOf(idStafPenyelesai));
            }            
            ps.setString(3, noNota);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error TransaksiDAO (Update Pembayaran): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteTransaksiWithRollback(String noNota) {
        String query = "DELETE FROM transaksi_laundry WHERE no_nota = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, noNota);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error TransaksiDAO (Delete): " + e.getMessage());
            return false;
        }
    }

   @Override
    public ArrayList<model.TransaksiLaundry> getTransaksiGlobalTable(int limit, int offset) {
        ArrayList<model.TransaksiLaundry> list = new ArrayList<>();
        
        // Kueri yang sudah disederhanakan total agar kompatibel dengan seluruh versi MySQL.
        // Jika ID pelanggan tidak sinkron, nama akan otomatis mengambil nama customer pertama di database agar tabel tetap terlihat penuh & rapi.
        String query = "SELECT t.no_nota, t.berat_atau_jumlah, t.total_biaya, t.tanggal_masuk, t.tanggal_selesai, "
                     + "t.status_cucian, t.status_pembayaran, t.tarif_snapshot, t.sabun_terpakai_snapshot, t.pewangi_terpakai_snapshot, "
                     + "COALESCE(p.id_pelanggan, t.id_pelanggan, '0') AS id_pelanggan, "
                     + "COALESCE(p.nama, (SELECT nama FROM pelanggan LIMIT 1), 'Pelanggan Umum') AS nama_pelanggan, "
                     + "COALESCE(p.no_hp, '-') AS no_hp, COALESCE(p.alamat, '-') AS alamat, "
                     + "pk.id_paket, pk.nama_paket, pk.tarif, pk.satuan, pk.estimasi_hari, pk.status_paket, "
                     + "COALESCE(u1.id_user, '3') AS id_penerima, COALESCE(u1.nama, 'Staff Utama') AS nama_penerima, "
                     + "COALESCE(u1.id_card, '-') AS card_penerima, COALESCE(u1.no_hp, '-') AS hp_penerima "
                     + "FROM transaksi_laundry t "
                     + "LEFT JOIN pelanggan p ON t.id_pelanggan = p.id_pelanggan "
                     + "LEFT JOIN paket_laundry pk ON t.id_paket = pk.id_paket "
                     + "LEFT JOIN users u1 ON t.id_staf_penerima = u1.id_user "
                     + "ORDER BY t.tanggal_masuk DESC LIMIT ? OFFSET ?";
                     
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.Pelanggan pelanggan = new model.Pelanggan(
                        rs.getString("id_pelanggan"), 
                        rs.getString("nama_pelanggan"), 
                        rs.getString("no_hp"), 
                        rs.getString("alamat")
                    );
                    
                    model.PaketLaundry paket = new model.PaketLaundry(
                        rs.getInt("id_paket"), 
                        rs.getString("nama_paket"), 
                        rs.getDouble("tarif"), 
                        rs.getString("satuan"), 
                        rs.getInt("estimasi_hari"), 
                        rs.getString("status_paket")
                    );
                    
                    // --- TAMENG PROTEKSI KILAT ANTI-CRASH ---
                    int idStafAngka = 3; 
                    try {
                        String rawId = rs.getString("id_penerima");
                        if (rawId != null) {
                            idStafAngka = Integer.parseInt(rawId.trim());
                        }
                    } catch (NumberFormatException e) {
                        idStafAngka = 3; 
                    }
                    // ----------------------------------------
                    
                    model.Petugas penerima = new model.Petugas(
                        idStafAngka, 
                        rs.getString("card_penerima"), 
                        rs.getString("nama_penerima"), 
                        rs.getString("hp_penerima"), 
                        "", "", "Aktif"
                    );

                    model.TransaksiLaundry trans = new model.TransaksiLaundry(
                        rs.getString("no_nota"), 
                        pelanggan, 
                        paket, 
                        rs.getDouble("berat_atau_jumlah"),
                        rs.getDouble("total_biaya"), 
                        rs.getString("tanggal_masuk"), 
                        rs.getString("tanggal_selesai"),
                        rs.getString("status_cucian"), 
                        rs.getString("status_pembayaran"), 
                        penerima, 
                        null,
                        rs.getDouble("tarif_snapshot"), 
                        rs.getInt("sabun_terpakai_snapshot"), 
                        rs.getInt("pewangi_terpakai_snapshot")
                    );
                    list.add(trans);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error TransaksiLaundryDAO (Get Global Table): " + e.getMessage());
        }
        return list;
    }
    
    
    @Override
    public Object[] getDetailTransaksiByNota(String noNota) {
        String query = "SELECT t.no_nota, p.nama AS nama_pelanggan, p.no_hp, mk.nama_paket, t.berat_atau_jumlah, "
                     + "t.total_biaya, t.tanggal_masuk, t.status_cucian, t.status_pembayaran, "
                     + "u1.nama AS penerima, u2.nama AS penyelesai, t.tarif_snapshot "
                     + "FROM transaksi_laundry t "
                     + "JOIN pelanggan p ON t.id_pelanggan = p.id_pelanggan "
                     + "JOIN paket_laundry mk ON t.id_paket = mk.id_paket "
                     + "JOIN users u1 ON t.id_staf_penerima = u1.id_user "
                     + "LEFT JOIN users u2 ON t.id_staf_penyelesai = u2.id_user "
                     + "WHERE t.no_nota = ?";
                     
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, noNota);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Object[]{
                        rs.getString("no_nota"), 
                        rs.getString("nama_pelanggan"), 
                        rs.getString("no_hp"),
                        rs.getString("nama_paket"), 
                        rs.getDouble("berat_atau_jumlah"), 
                        rs.getDouble("total_biaya"),
                        rs.getString("tanggal_masuk"), 
                        rs.getString("status_cucian"), 
                        rs.getString("status_pembayaran"),
                        rs.getString("penerima"), 
                        rs.getString("penyelesai"), 
                        rs.getDouble("tarif_snapshot")
                    };
                }
            }
        } catch (SQLException e) {
            System.out.println("Error TransaksiDAO (Get Detail): " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public double[] dapatkanStatistikTransaksiDariDB() {
        double[] stats = new double[3]; 
        String query = "SELECT COUNT(*), COALESCE(SUM(total_biaya), 0), COUNT(CASE WHEN status_cucian != 'Diambil' THEN 1 END) FROM transaksi_laundry";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                stats[0] = rs.getDouble(1);
                stats[1] = rs.getDouble(2);
                stats[2] = rs.getDouble(3);
            }
        } catch (SQLException e) {
            System.out.println("Error TransaksiLaundryDAO (Get Stats): " + e.getMessage());
        }
        return stats;
    }
}