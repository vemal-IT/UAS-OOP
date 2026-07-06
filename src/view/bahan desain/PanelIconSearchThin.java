package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconSearchThin extends JPanel {
    private Color iconColor = new Color(170, 190, 200); 
    public PanelIconSearchThin() { setOpaque(false); }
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
        // Lingkaran (Digeser sedikit ke kiri atas agar gagangnya seimbang)
        int r = (int)(size * 0.45);
        int offset = (int)(size * 0.06);
        int circleCx = cx - offset;
        int circleCy = cy - offset;
        g2.drawOval(circleCx - r/2, circleCy - r/2, r, r);
        
        // Gagang
        int startX = circleCx + (int)(r/2 * 0.707);
        int startY = circleCy + (int)(r/2 * 0.707);
        int endX = cx + (int)(size * 0.3);
        int endY = cy + (int)(size * 0.3);
        g2.drawLine(startX, startY, endX, endY);
        
        g2.dispose();
    } 
}
