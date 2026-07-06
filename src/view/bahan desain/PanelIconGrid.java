package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconGrid extends JPanel {
    private Color iconColor = new Color(170, 190, 200); 
    public PanelIconGrid() { setOpaque(false); }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2, cy = getHeight() / 2, size = Math.min(getWidth(), getHeight());
        g2.setColor(iconColor);
        g2.setStroke(new BasicStroke(size * 0.06f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        // Kalkulasi ukuran dan jarak 4 kotak
        int gw = (int)(size * 0.6); 
        int spacing = (int)(size * 0.08); 
        int sw = (gw - spacing) / 2; // Ukuran satu kotak kecil
        int r = (int)(size * 0.12); // Sudut membulat yang lembut
        int halfSpace = spacing / 2;
        // Kiri Atas
        g2.drawRoundRect(cx - sw - halfSpace, cy - sw - halfSpace, sw, sw, r, r);
        // Kanan Atas
        g2.drawRoundRect(cx + halfSpace, cy - sw - halfSpace, sw, sw, r, r);
        // Kiri Bawah
        g2.drawRoundRect(cx - sw - halfSpace, cy + halfSpace, sw, sw, r, r);
        // Kanan Bawah
        g2.drawRoundRect(cx + halfSpace, cy + halfSpace, sw, sw, r, r);
        
        g2.dispose();
    } 
}
