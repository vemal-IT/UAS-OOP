package view;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelKiriPremium extends JPanel {
    public PanelKiriPremium() {
        setOpaque(false); // Transparan agar efek lukisan kita terlihat
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        /* ==========================================
           1. MENGGAMBAR BACKGROUND GRADASI
           ========================================== */
        Color warnaAtas = getBackground(); // Mengambil warna yang Anda set di NetBeans
        
        // Membuat warna bawah menjadi lebih gelap (kurangi nilai RGB 50 poin)
        int r = Math.max(warnaAtas.getRed() - 50, 0);
        int gr = Math.max(warnaAtas.getGreen() - 50, 0);
        int b = Math.max(warnaAtas.getBlue() - 50, 0);
        Color warnaBawah = new Color(r, gr, b);
        GradientPaint gradient = new GradientPaint(
                0, 0, warnaAtas, 
                0, getHeight(), warnaBawah
        );
        g2.setPaint(gradient);
        g2.fillRect(0, 0, getWidth(), getHeight());
        /* ==========================================
           2. MENGGAMBAR ORNAMEN (Watermark)
           ========================================== */
        // Mengatur transparansi sangat tipis (5%) agar terkesan mewah & tidak norak
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.05f));
        g2.setColor(Color.WHITE); // Warna ornamen putih transparan
        
        // Ornamen 1: Garis Cincin Tebal di Kiri Atas
        g2.setStroke(new BasicStroke(40f));
        g2.drawOval(-100, -100, 350, 350);
        // Ornamen 2: Garis Cincin Sangat Besar di Kanan Bawah
        g2.setStroke(new BasicStroke(60f));
        g2.drawOval(getWidth() - 250, getHeight() - 250, 600, 600);
        
        // Ornamen 3: Lingkaran Padat di Kiri Bawah
        g2.fillOval(-100, getHeight() - 150, 250, 250);
        // Jangan hapus ini agar komponen (Ikon & Teks) tidak tertimpa background
        super.paintComponent(g); 
        g2.dispose();
    }
}
