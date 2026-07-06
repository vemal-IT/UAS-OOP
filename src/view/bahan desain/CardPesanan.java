package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class CardPesanan extends JPanel {
    
    private Color bgCard = new Color(240, 248, 241); 
    private Color bgIconBox = new Color(220, 240, 225); 
    private Color iconColor = new Color(110, 145, 120); 
    public CardPesanan() {
        setOpaque(false);
        setBorder(new EmptyBorder(15, 80, 15, 15)); 
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(bgCard);
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
        
        int iconBoxSize = 54;
        int yBox = (getHeight() - iconBoxSize) / 2;
        int xBox = 15;
        g2.setColor(bgIconBox);
        g2.fillRoundRect(xBox, yBox, iconBoxSize, iconBoxSize, 16, 16);
        
        // Gambar Ikon Jam
        g2.setColor(iconColor);
        g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int cx = xBox + iconBoxSize / 2;
        int cy = yBox + iconBoxSize / 2;
        
        int r = 24; // Diameter Jam
        g2.drawOval(cx - r/2, cy - r/2, r, r);
        
        // Jarum Menit (Lurus ke 12)
        g2.drawLine(cx, cy, cx, cy - r/2 + 5);
        // Jarum Jam (Miring ke angka 4)
        g2.drawLine(cx, cy, cx + 4, cy + 4);
        
        g2.dispose();
    }
}