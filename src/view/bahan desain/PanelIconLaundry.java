package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconLaundry extends JPanel {
    public PanelIconLaundry() {
        setOpaque(false); // Background asli transparan
        setPreferredSize(new Dimension(80, 80)); // Ukuran kotak luar icon (default)
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        
        // Agar gambar ikon halus (tidak kotak-kotak)
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        /* 1. MENGGAMBAR KOTAK LATAR BELAKANG */
        // Warna background kotak (putih transparan/pudar)
        g2.setColor(new Color(255, 255, 255, 15)); 
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
        
        // Garis pinggir kotak (tipis)
        g2.setColor(new Color(255, 255, 255, 30)); 
        g2.setStroke(new BasicStroke(1.0f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
        /* 2. MENGGAMBAR IKON MESIN CUCI */
        g2.setColor(new Color(133, 178, 153)); // Warna hijau pastel terang sesuai screenshot
        g2.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)); // Ketebalan garis mesin cuci
        
        // Menentukan posisi tengah (center) agar ikon berada pas di tengah kotak
        int iconW = 40; // Lebar mesin cuci
        int iconH = 50; // Tinggi mesin cuci
        int cx = (getWidth() - iconW) / 2;
        int cy = (getHeight() - iconH) / 2;
        // Bodi Mesin Cuci
        g2.drawRoundRect(cx, cy, iconW, iconH, 12, 12);
        // Pintu Mesin Cuci (Lingkaran Tengah)
        int doorSize = 24;
        g2.drawOval(cx + (iconW - doorSize)/2, cy + 16, doorSize, doorSize);
        // Gelombang Air di dalam Pintu (Garis bergelombang)
        g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawArc(cx + 12, cy + 24, 8, 8, 0, -180); // Lengkungan bawah
        g2.drawArc(cx + 20, cy + 24, 8, 8, 0, 180);  // Lengkungan atas
        // Tombol-tombol di bagian atas mesin cuci
        g2.fillOval(cx + 6, cy + 6, 4, 4);  // Tombol 1
        g2.fillOval(cx + 14, cy + 6, 4, 4); // Tombol 2
        g2.fillOval(cx + 22, cy + 6, 4, 4); // Tombol 3
        g2.fillRect(cx + 30, cy + 6, 5, 4); // Layar kotak kecil di kanan atas
        g2.dispose();
    }
}
