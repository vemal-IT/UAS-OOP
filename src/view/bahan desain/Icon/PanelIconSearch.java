package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconSearch extends JPanel {
    private Color iconColor = new Color(133, 178, 153); 
    public PanelIconSearch() { setOpaque(false); }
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
        // Lingkaran
        int r = (int)(size * 0.4);
        int offset = (int)(size * 0.05);
        g2.drawOval(cx - r/2 - offset, cy - r/2 - offset, r, r);
        
        // Gagang
        int startX = cx - offset + (int)(r/2 * 0.707);
        int startY = cy - offset + (int)(r/2 * 0.707);
        int endX = cx + (int)(size * 0.25);
        int endY = cy + (int)(size * 0.25);
        g2.drawLine(startX, startY, endX, endY);
        
        g2.dispose();
    }
}
