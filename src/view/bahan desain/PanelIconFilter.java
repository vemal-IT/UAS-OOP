package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconFilter extends JPanel {
    private Color iconColor = new Color(170, 190, 200); // Abu-abu kebiruan
    public PanelIconFilter() { setOpaque(false); }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2, cy = getHeight() / 2, size = Math.min(getWidth(), getHeight());
        
        g2.setColor(iconColor);
        // Garis tipis & ujung membulat yang elegan
        g2.setStroke(new BasicStroke(size * 0.06f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        // Kalkulasi proporsi corong
        int w = (int)(size * 0.6);
        int h = (int)(size * 0.65);
        int neckW = (int)(size * 0.15); // Lebar leher corong
        
        int topY = cy - h/2;
        int bottomY = cy + h/2;
        int neckY = cy + (int)(size * 0.05); // Titik di mana corong menyempit
        // Menggambar jalur (Path) ikon Filter
        Path2D filter = new Path2D.Double();
        filter.moveTo(cx - w/2, topY); // Kiri Atas
        filter.lineTo(cx + w/2, topY); // Kanan Atas
        filter.lineTo(cx + neckW/2, neckY); // Turun miring ke leher kanan
        filter.lineTo(cx + neckW/2, bottomY - (int)(size * 0.1)); // Ujung kanan bawah (Lebih pendek)
        filter.lineTo(cx - neckW/2, bottomY); // Ujung kiri bawah (Miring ke bawah)
        filter.lineTo(cx - neckW/2, neckY); // Naik lurus ke leher kiri
        filter.closePath(); // Tutup kembali ke Kiri Atas
        
        g2.draw(filter);
        
        g2.dispose();
    }  
}
