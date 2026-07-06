package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconCreate extends JPanel {
    private Color iconColor = new Color(150, 255, 150); // Default hijau muda
    public PanelIconCreate() { setOpaque(false); }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2, cy = getHeight() / 2, size = Math.min(getWidth(), getHeight());
        g2.setColor(iconColor);
        g2.setStroke(new BasicStroke(size * 0.1f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        // Lingkaran luar
        int r = (int)(size * 0.7);
        g2.drawOval(cx - r/2, cy - r/2, r, r);
        
        // Simbol Plus di tengah
        int pl = (int)(size * 0.35);
        g2.drawLine(cx - pl/2, cy, cx + pl/2, cy); // Garis horizontal
        g2.drawLine(cx, cy - pl/2, cx, cy + pl/2); // Garis vertikal
        
        g2.dispose();
    }  
}
