package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconTelepon extends JPanel {
    private Color iconColor = new Color(170, 190, 200); 
    public PanelIconTelepon() { setOpaque(false); }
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
        // Menggunakan kurva Bezier presisi tinggi (Mulus tanpa sudut kaku)
        float scale = size / 24f; 
        float dx = cx - (12.5f * scale); 
        float dy = cy - (12.75f * scale); 
        Path2D p = new Path2D.Double();
        // Earpiece Atas
        p.moveTo(dx + 6.5 * scale, dy + 3 * scale);
        p.curveTo(dx + 7.5 * scale, dy + 3 * scale, dx + 8.5 * scale, dy + 3.5 * scale, dx + 9 * scale, dy + 4.5 * scale);
        p.lineTo(dx + 10.5 * scale, dy + 7.5 * scale);
        p.curveTo(dx + 11 * scale, dy + 8.5 * scale, dx + 10.5 * scale, dy + 9.5 * scale, dx + 9.5 * scale, dy + 10 * scale);
        p.lineTo(dx + 8.5 * scale, dy + 10.5 * scale);
        // Lengkungan Gagang Dalam
        p.curveTo(dx + 9.5 * scale, dy + 13.5 * scale, dx + 11.5 * scale, dy + 15.5 * scale, dx + 14.5 * scale, dy + 16.5 * scale);
        p.lineTo(dx + 15 * scale, dy + 15.5 * scale);
        // Earpiece Bawah
        p.curveTo(dx + 15.5 * scale, dy + 14.5 * scale, dx + 16.5 * scale, dy + 14 * scale, dx + 17.5 * scale, dy + 14.5 * scale);
        p.lineTo(dx + 20.5 * scale, dy + 16 * scale);
        p.curveTo(dx + 21.5 * scale, dy + 16.5 * scale, dx + 22 * scale, dy + 17.5 * scale, dx + 22 * scale, dy + 18.5 * scale);
        p.lineTo(dx + 22 * scale, dy + 20.5 * scale);
        p.curveTo(dx + 22 * scale, dy + 22 * scale, dx + 20.5 * scale, dy + 22.5 * scale, dx + 19.5 * scale, dy + 22.5 * scale);
        // Lengkungan Punggung Luar (Super mulus)
        p.curveTo(dx + 10 * scale, dy + 22 * scale, dx + 3 * scale, dy + 15 * scale, dx + 3 * scale, dy + 5.5 * scale);
        p.curveTo(dx + 3 * scale, dy + 4.5 * scale, dx + 3.5 * scale, dy + 3 * scale, dx + 5 * scale, dy + 3 * scale);
        p.closePath();
        g2.draw(p);
        g2.dispose();
    }
}
