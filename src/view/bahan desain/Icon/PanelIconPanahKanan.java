package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconPanahKanan extends JPanel {
    private Color iconColor = new Color(133, 178, 153); 
    public PanelIconPanahKanan() { setOpaque(false); }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2, cy = getHeight() / 2, size = Math.min(getWidth(), getHeight());
        
        g2.setColor(iconColor);
        // Garis tipis dan sudut membulat yang elegan
        g2.setStroke(new BasicStroke(size * 0.06f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int w = (int)(size * 0.4); // Panjang batang panah
        int ah = (int)(size * 0.15); // Ukuran kepala panah
        Path2D arrow = new Path2D.Double();
        // Batang panah
        arrow.moveTo(cx - w/2, cy); // Buntut (kiri)
        arrow.lineTo(cx + w/2, cy); // Ujung (kanan)
        
        // Kepala panah (atas ke ujung, lalu bawah ke ujung)
        arrow.moveTo(cx + w/2 - ah, cy - ah);
        arrow.lineTo(cx + w/2, cy);
        arrow.lineTo(cx + w/2 - ah, cy + ah);
        
        g2.draw(arrow);
        g2.dispose();
    }   
}
