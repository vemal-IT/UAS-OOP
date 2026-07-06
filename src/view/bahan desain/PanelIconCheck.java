package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconCheck extends JPanel {
    // Opsi khusus agar warna centang bisa diganti dari Properties NetBeans
    // Default warnanya adalah Hijau Mint/Pastel sesuai screenshot Anda
    private Color warnaCentang = new Color(134, 194, 161); 
    public PanelIconCheck() {
        setOpaque(false); // Transparan agar background asli (panel gelap) terlihat
        setPreferredSize(new Dimension(24, 24)); // Ukuran bawaan (kecil)
    }
    // --- Sinergi dengan NetBeans Properties ---
    public Color getWarnaCentang() {
        return warnaCentang;
    }
    public void setWarnaCentang(Color warnaCentang) {
        this.warnaCentang = warnaCentang;
        repaint(); // Langsung update saat diganti
    }
    // ------------------------------------------
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        
        // Anti-aliasing agar garis centangnya mulus dan elegan
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(warnaCentang);
        
        // Ketebalan garis dibuat otomatis mengikuti besar panel (sekitar 12% dari lebar)
        float ketebalan = Math.max(2f, getWidth() * 0.12f); 
        
        // CAP_ROUND dan JOIN_ROUND inilah yang membuat ujung dan sudut siku centangnya menjadi membulat
        g2.setStroke(new BasicStroke(ketebalan, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        /* 
           Menentukan titik koordinat (X,Y) untuk menggambar garis centang:
           Titik 1 (Kiri) -> Titik 2 (Bawah/Sudut) -> Titik 3 (Kanan Atas)
        */
        int x1 = (int) (getWidth() * 0.25);
        int y1 = (int) (getHeight() * 0.55);
        
        int x2 = (int) (getWidth() * 0.45);
        int y2 = (int) (getHeight() * 0.75);
        
        int x3 = (int) (getWidth() * 0.75);
        int y3 = (int) (getHeight() * 0.35);
        // Menggambar garis lengkung pertama (turun)
        g2.drawLine(x1, y1, x2, y2);
        // Menggambar garis lengkung kedua (naik)
        g2.drawLine(x2, y2, x3, y3);
        g2.dispose();
    } 
}
