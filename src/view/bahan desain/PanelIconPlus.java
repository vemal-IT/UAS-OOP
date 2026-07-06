package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconPlus extends JPanel {
    private Color iconColor = new Color(170, 190, 200); // Abu-abu kebiruan
    public PanelIconPlus() { setOpaque(false); }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2, cy = getHeight() / 2, size = Math.min(getWidth(), getHeight());
        
        g2.setColor(iconColor);
        // Garis lebih tipis (0.06) agar elegan seperti di screenshot
        g2.setStroke(new BasicStroke(size * 0.06f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int l = (int)(size * 0.6); // Panjang garis
        
        g2.drawLine(cx - l/2, cy, cx + l/2, cy); // Horizontal
        g2.drawLine(cx, cy - l/2, cx, cy + l/2); // Vertikal
        
        g2.dispose();
    } 
}
