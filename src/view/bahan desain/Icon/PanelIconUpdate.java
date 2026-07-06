package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconUpdate extends JPanel {
    private Color iconColor = new Color(133, 178, 153); 
    public PanelIconUpdate() { setOpaque(false); }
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
        // Miringkan kanvas 45 derajat agar pensil terlihat menulis
        g2.rotate(Math.toRadians(45), cx, cy);
        int l = (int)(size * 0.55); // Panjang
        int w = (int)(size * 0.22); // Lebar
        // Bodi Pensil
        g2.drawRect(cx - w/2, cy - l/2, w, l);
        g2.drawLine(cx, cy - l/2, cx, cy + l/2); // Garis tengah bodi
        // Mata pensil (Segitiga bawah)
        Path2D tip = new Path2D.Double();
        tip.moveTo(cx - w/2, cy + l/2);
        tip.lineTo(cx, cy + l/2 + (int)(size * 0.15));
        tip.lineTo(cx + w/2, cy + l/2);
        g2.draw(tip);
        // Penghapus melengkung (Atas)
        g2.drawArc(cx - w/2, cy - l/2 - w/2, w, w, 0, 180);
        g2.drawLine(cx - w/2 - 2, cy - l/2 + 2, cx + w/2 + 2, cy - l/2 + 2); // Cincin penghapus
        
        g2.dispose();
    } 
}
