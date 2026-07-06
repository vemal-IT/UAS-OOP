package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconUser extends JPanel {
    public PanelIconUser() {
        setOpaque(false); // Transparan agar ujung kotak asli tidak terlihat
        setPreferredSize(new Dimension(70, 70)); // Ukuran bawaan yang pas
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        
        // Anti-aliasing agar garis ikon bulat mulus dan elegan
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        /* ==========================================
           1. KOTAK LATAR BELAKANG IKON
           ========================================== */
        g2.setColor(new Color(230, 245, 235)); // Warna hijau mint/pastel super muda
        // Angka 30 adalah tingkat kelengkungan sudut kotaknya
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
        /* ==========================================
           2. MENGGAMBAR IKON "ORANG"
           ========================================== */
        g2.setColor(new Color(55, 110, 85)); // Warna hijau gelap tegas
        
        // Ketebalan garis dibuat otomatis mengikuti besar panel (6% dari lebar panel)
        float ketebalan = getWidth() * 0.06f; 
        // CAP_ROUND membuat ujung-ujung garis badan menjadi bulat/tumpul persis seperti gambar Anda
        g2.setStroke(new BasicStroke(ketebalan, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int cx = getWidth() / 2; // Mencari titik tengah horizontal
        // Rumus Proporsi agar bentuknya selalu stabil saat panel diubah ukurannya
        int headSize = (int) (getWidth() * 0.25);
        int headY = (int) (getHeight() * 0.26);
        
        int bodyWidth = (int) (getWidth() * 0.45);
        int bodyHeight = (int) (getHeight() * 0.35);
        int bodyY = (int) (getHeight() * 0.58);
        // a) Menggambar Kepala (Lingkaran)
        g2.drawOval(cx - (headSize/2), headY, headSize, headSize);
        // b) Menggambar Badan (Garis Lengkung / Busur)
        // Angka 0, 180 artinya menggambar busur dari arah Kanan (jam 3) ditarik melengkung ke atas sampai arah Kiri (jam 9)
        g2.drawArc(cx - (bodyWidth/2), bodyY, bodyWidth, bodyHeight, 0, 180);
        g2.dispose();
    }  
}
