package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconRumah extends JPanel {
    private Color iconColor = new Color(133, 178, 153); 
    public PanelIconRumah() { setOpaque(false); }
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
        int w = (int)(size * 0.55);
        int h = (int)(size * 0.55);
        // 1. Menggambar Atap Segitiga
        Path2D roof = new Path2D.Double();
        int eave = (int)(size * 0.05); // Lebar kanopi atap
        roof.moveTo(cx - w/2 - eave, cy); // Ujung atap kiri
        roof.lineTo(cx, cy - h/2); // Puncak atap (Tengah Atas)
        roof.lineTo(cx + w/2 + eave, cy); // Ujung atap kanan
        g2.draw(roof);
        // 2. Menggambar Dinding Rumah (Menempel presisi di bawah atap)
        int inset = (int)(w * 0.15); 
        Path2D walls = new Path2D.Double();
        walls.moveTo(cx - w/2 + inset, cy - inset); // Tembok kiri menempel atap
        walls.lineTo(cx - w/2 + inset, cy + h/2); // Tembok kiri turun ke lantai
        walls.lineTo(cx + w/2 - inset, cy + h/2); // Lantai rumah
        walls.lineTo(cx + w/2 - inset, cy - inset); // Tembok kanan naik ke atap
        g2.draw(walls);
        // 3. Menggambar Pintu
        int doorW = (int)(w * 0.25);
        int doorH = (int)(h * 0.35);
        Path2D door = new Path2D.Double();
        door.moveTo(cx - doorW/2, cy + h/2); // Kiri Bawah pintu
        door.lineTo(cx - doorW/2, cy + h/2 - doorH); // Kiri Atas pintu
        door.lineTo(cx + doorW/2, cy + h/2 - doorH); // Kanan Atas pintu
        door.lineTo(cx + doorW/2, cy + h/2); // Kanan Bawah pintu
        g2.draw(door);
        
        g2.dispose();
    }   
}
