package view;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class GradienPanel extends JPanel {
    private Color colorStart;
    private Color colorEnd;
    // Constructor bawaan
    public GradienPanel() {
        // Warna default (Biru tua ke Biru lebih gelap)
        this.colorStart = new Color(42, 50, 86); 
        this.colorEnd = new Color(20, 25, 50);
    }
    // Constructor custom
    public GradienPanel(Color colorStart, Color colorEnd) {
        this.colorStart = colorStart;
        this.colorEnd = colorEnd;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        // Membuat hasil render lebih halus
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        int w = getWidth();
        int h = getHeight();
        // Membuat gradien dari kiri atas (0,0) ke kanan bawah (w,h)
        GradientPaint gp = new GradientPaint(0, 0, colorStart, w, h, colorEnd);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }
}
