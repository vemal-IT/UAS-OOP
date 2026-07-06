package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelBackgroundGradient extends JPanel {
    
    // Warna Gradasi (Sesuai dengan screenshot kedua Anda)
    private Color colorStart = new Color(21, 87, 134);  // Biru Terang (Kiri Atas)
    private Color colorEnd = new Color(9, 44, 76);      // Biru Gelap (Kanan Bawah)
    
    public PanelBackgroundGradient() {
        setOpaque(false); // Agar kita bisa melukis background sendiri
    }
    public Color getColorStart() { return colorStart; }
    public void setColorStart(Color colorStart) { this.colorStart = colorStart; repaint(); }
    public Color getColorEnd() { return colorEnd; }
    public void setColorEnd(Color colorEnd) { this.colorEnd = colorEnd; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        
        // Anti-aliasing agar ornamen melengkung dengan sangat mulus
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 1. MENGGAMBAR GRADASI (Dari pojok kiri atas ke kanan bawah)
        GradientPaint gp = new GradientPaint(0, 0, colorStart, getWidth(), getHeight(), colorEnd);
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
        
        // 2. MENGGAMBAR ORNAMEN (Watermark putih super transparan)
        g2.setColor(new Color(255, 255, 255, 12)); // Alpha 12 = Sangat transparan
        
        int size = Math.max(getWidth(), getHeight());
        
        // Ornamen Lingkaran Penuh (Kiri Bawah)
        int r1 = (int) (size * 0.4); 
        g2.fillOval(-r1/3, getHeight() - (r1 * 2 / 3), r1, r1);
        
        // Ornamen Cincin Tebal (Kanan Atas)
        int r2 = (int) (size * 0.55); 
        g2.setStroke(new BasicStroke(r2 * 0.15f)); 
        g2.drawOval(getWidth() - (r2 * 2 / 3), -r2/3, r2, r2);
        
        g2.dispose();
    }
}
