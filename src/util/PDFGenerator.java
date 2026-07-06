/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author nogit
 */
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
public class PDFGenerator {
    public static void buatFaktur(String noNota, String namaPelanggan, double berat, double total, String tgl) {
        try {
            // Tentukan lokasi simpan (Folder 'Faktur' di dalam folder proyek)
            String filename = "Faktur_" + noNota + ".pdf";
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(filename));
            
            document.open();
            
            // Judul Faktur
            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            document.add(new Paragraph("STRUK LAUNDRY VEMAL", fontTitle));
            document.add(new Paragraph("No Nota: " + noNota));
            document.add(new Paragraph("Tanggal: " + tgl));
            document.add(new Paragraph("-------------------------------------------------"));
            
            // Detail
            document.add(new Paragraph("Pelanggan: " + namaPelanggan));
            document.add(new Paragraph("Berat: " + berat + " Kg"));
            document.add(new Paragraph("Total Bayar: Rp " + total));
            
            document.add(new Paragraph("-------------------------------------------------"));
            document.add(new Paragraph("Terima kasih telah menggunakan jasa kami!"));
            
            document.close();
            javax.swing.JOptionPane.showMessageDialog(null, "PDF Berhasil disimpan sebagai: " + filename);
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "Gagal membuat PDF: " + e.getMessage());
        }
    }
}