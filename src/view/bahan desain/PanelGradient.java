package view;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelGradient extends JPanel {
    
    public PanelGradient() {
        setOpaque(false); // Wajib false agar gradasi kita yang muncul
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // 1. Ambil warna "lama" yang Anda seting di Properties NetBeans
        Color warnaAtas = getBackground();
        
        // 2. Otomatis membuat warna tersebut menjadi lebih gelap untuk bagian bawah
        // (Dikurangi 40 poin RGB-nya)
        int r = Math.max(warnaAtas.getRed() - 40, 0);
        int gCol = Math.max(warnaAtas.getGreen() - 40, 0);
        int b = Math.max(warnaAtas.getBlue() - 40, 0);
        Color warnaBawah = new Color(r, gCol, b);
        // 3. Menggambar efek gradasi dari atas ke bawah
        GradientPaint gradient = new GradientPaint(
                0, 0, warnaAtas,             // Titik mulai (atas)
                0, getHeight(), warnaBawah   // Titik akhir (bawah)
        );
        g2.setPaint(gradient);
        g2.fillRect(0, 0, getWidth(), getHeight());
        super.paintComponent(g); 
        g2.dispose();
    } 
}
