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

public interface ITransaksiLaundryDAO {
    // Memasukkan nota transaksi baru beserta rekaman snapshot tarif dan snapshot pemakaian logistik
    boolean insertTransaksi(String noNota, int idPelanggan, int idPaket, double berat, double total, 
                            String tglMasuk, int idStafPenerima, double tarifSnap, int sabunSnap, int pewangiSnap);
    
    // Mengubah status cucian harian secara manual oleh petugas kasir (Antrean -> Proses -> Selesai -> Diambil)
    boolean updateStatusCucian(String noNota, String statusBaru, int idStafPenyelesai);
    
    // Mengubah status pembayaran nota (Belum Lunas -> Lunas) sekaligus mencatat aktor penyelesainya
    boolean updateStatusPembayaran(String noNota, String statusBayarBaru, int idStafPenyelesai);
    
    // Mengapus transaksi oleh Admin dilengkapi dengan pengembalian stok otomatis (Inventory Rollback)
    boolean deleteTransaksiWithRollback(String noNota);
    
    // Mengambil data ringkasan transaksi global untuk keperluan tabel berhalaman (Pagination)
   ArrayList<model.TransaksiLaundry> getTransaksiGlobalTable(int limit, int offset);
    
    // Mengambil data detail satu nota transaksi secara lengkap untuk bahan mentah cetak PDF Faktur
    Object[] getDetailTransaksiByNota(String noNota);
    
    double[] dapatkanStatistikTransaksiDariDB();
}
