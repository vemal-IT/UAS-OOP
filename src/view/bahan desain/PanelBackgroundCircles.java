package view;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelBackgroundCircles extends JPanel {
    
    public PanelBackgroundCircles() {
        // Default warna latar belakang biru gelap
        // Anda bisa menggantinya lewat jendela Properties nanti
        setBackground(new Color(36, 52, 71)); 
    }
    @Override
    protected void paintComponent(Graphics g) {
        // 1. Gambar latar belakang solid utamanya dulu
        super.paintComponent(g); 
        
        Graphics2D g2 = (Graphics2D) g.create();
        
        // 2. Agar pinggiran lingkaran sangat halus (tidak pixelated)
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 3. Mengatur Transparansi Lingkaran (Opacity)
        // Angka 0.04f artinya tingkat ketebalan hanya 4% (sangat samar)
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.04f));
        
        // 4. Set warna lingkaran (Putih transparan akan terlihat seperti biru terang yang elegan)
        g2.setColor(Color.WHITE); 
        
        /* 5. MENGGAMBAR LINGKARAN (Posisi X, Posisi Y, Lebar, Tinggi) */
        // Catatan: Nilai minus (-) sengaja digunakan agar lingkarannya 
        // terpotong oleh pinggiran panel (seperti setengah/seperempat lingkaran)
        
        // Lingkaran 1: Besar di area Kiri Atas
        g2.fillOval(-150, -100, 500, 500); 
        
        // Lingkaran 2: Sangat besar di area Kiri Bawah
        g2.fillOval(-250, 300, 700, 700);
        
        // Lingkaran 3: Tambahan di area Kanan Bawah (opsional)
        g2.fillOval(getWidth() - 200, getHeight() - 150, 400, 400);
        
        // Jika Anda ingin lingkarannya berupa GARIS (seperti cincin) dan bukan isian padat,
        // Hapus g2.fillOval di atas dan gunakan g2.drawOval
        // g2.setStroke(new java.awt.BasicStroke(30f)); // Ketebalan garis
        // g2.drawOval(-150, -100, 500, 500);
        g2.dispose();
    } 
}
