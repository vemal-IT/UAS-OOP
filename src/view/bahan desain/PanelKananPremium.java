package view;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelKananPremium extends JPanel {
    public PanelKananPremium() {
        setOpaque(false); // Transparan agar efek lukisan terlihat
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        /* ==========================================
           1. MENGGAMBAR BACKGROUND GRADASI
           ========================================== */
        Color warnaAtas = getBackground(); // Mengambil warna Hijau dari NetBeans
        
        // Membuat warna bawah menjadi lebih gelap (kurangi nilai RGB 40 poin)
        int r = Math.max(warnaAtas.getRed() - 40, 0);
        int gr = Math.max(warnaAtas.getGreen() - 40, 0);
        int b = Math.max(warnaAtas.getBlue() - 40, 0);
        Color warnaBawah = new Color(r, gr, b);
        // Gradasi menyilang miring dari kiri atas ke kanan bawah (agar lebih dinamis)
        GradientPaint gradient = new GradientPaint(
                0, 0, warnaAtas, 
                getWidth(), getHeight(), warnaBawah
        );
        g2.setPaint(gradient);
        g2.fillRect(0, 0, getWidth(), getHeight());
        /* ==========================================
           2. MENGGAMBAR ORNAMEN (Watermark Tipis)
           ========================================== */
        // Transparansi ekstra tipis (hanya 3%) agar kotak form login tetap menonjol
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.03f));
        g2.setColor(Color.WHITE); 
        
        // Ornamen 1: Garis Cincin Besar di Pojok Kanan Atas
        g2.setStroke(new BasicStroke(50f));
        g2.drawOval(getWidth() - 150, -200, 400, 400);
        // Ornamen 2: Lingkaran Padat di Pojok Kiri Bawah
        g2.fillOval(-150, getHeight() - 200, 350, 350);
        // Menggambar form login putih di atasnya
        super.paintComponent(g); 
        g2.dispose();
    } 
}
