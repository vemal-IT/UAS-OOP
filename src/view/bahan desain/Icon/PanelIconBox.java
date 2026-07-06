package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconBox extends JPanel {
    
    // warna hijau
    private Color warnaGaris = new Color(133, 178, 153); 
    private float ketebalan = 3f;
    public PanelIconBox() {
        setOpaque(false);
        setPreferredSize(new Dimension(40, 40));
    }
    public Color getWarnaGaris() { return warnaGaris; }
    public void setWarnaGaris(Color warnaGaris) { this.warnaGaris = warnaGaris; repaint(); }
    public float getKetebalan() { return ketebalan; }
    public void setKetebalan(float ketebalan) { this.ketebalan = ketebalan; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(warnaGaris);
        g2.setStroke(new BasicStroke(ketebalan, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int size = (int) (Math.min(getWidth(), getHeight()) * 0.4);
        int dx = (int) (size * 0.866); // cos(30)
        int dy = (int) (size * 0.5);   // sin(30)
        // 1. Segienam luar (Outer Box)
        int[] x = {cx, cx + dx, cx + dx, cx, cx - dx, cx - dx};
        int[] y = {cy - size, cy - dy, cy + dy, cy + size, cy + dy, cy - dy};
        g2.drawPolygon(x, y, 6);
        // 2. Garis rusuk dalam (Y shape)
        g2.drawLine(cx, cy, cx, cy + size); // Bawah
        g2.drawLine(cx, cy, cx - dx, cy - dy); // Kiri atas
        g2.drawLine(cx, cy, cx + dx, cy - dy); // Kanan atas
        // 3. Dua garis detail di atap kotak
        int l1x = cx - (int)(dx * 0.4);
        int l1y = cy - (int)(size * 0.6);
        g2.drawLine(l1x, l1y, l1x + (int)(dx * 0.35), l1y + (int)(dy * 0.35));
        int l2x = cx - (int)(dx * 0.05);
        int l2y = cy - (int)(size * 0.3);
        g2.drawLine(l2x, l2y, l2x + (int)(dx * 0.35), l2y + (int)(dy * 0.35));
        g2.dispose();
        
    }  
}
