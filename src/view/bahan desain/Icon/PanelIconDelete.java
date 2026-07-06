package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconDelete extends JPanel {
    private Color iconColor = new Color(255, 100, 100); // Default merah muda
    public PanelIconDelete() { setOpaque(false); }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2, cy = getHeight() / 2, size = Math.min(getWidth(), getHeight());
        g2.setColor(iconColor);
        g2.setStroke(new BasicStroke(size * 0.09f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int boxW = (int)(size * 0.45), boxH = (int)(size * 0.55);
        int top = cy - boxH / 2, bottom = cy + boxH / 2;
        // Tutup & Gagang
        g2.drawLine(cx - boxW/2 - 4, top, cx + boxW/2 + 4, top);
        int hW = (int)(size * 0.15), hH = (int)(size * 0.08);
        g2.drawRoundRect(cx - hW/2, top - hH, hW, hH, 4, 4);
        
        // Bodi tempat sampah melengkung ke bawah
        Path2D bin = new Path2D.Double();
        int bTop = top + (int)(size * 0.05);
        bin.moveTo(cx - boxW/2 + 2, bTop);
        bin.lineTo(cx - boxW/3, bottom - 4);
        bin.quadTo(cx - boxW/3, bottom, cx - boxW/3 + 4, bottom);
        bin.lineTo(cx + boxW/3 - 4, bottom);
        bin.quadTo(cx + boxW/3, bottom, cx + boxW/3, bottom - 4);
        bin.lineTo(cx + boxW/2 - 2, bTop);
        g2.draw(bin);
        
        // Garis vertikal di dalam tong
        g2.drawLine(cx - boxW/6, top + (int)(size * 0.2), cx - boxW/6, bottom - (int)(size * 0.15));
        g2.drawLine(cx + boxW/6, top + (int)(size * 0.2), cx + boxW/6, bottom - (int)(size * 0.15));
        
        g2.dispose();
    } 
}
