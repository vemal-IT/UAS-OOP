package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class CardTransaksi extends JPanel {
    
    // Palet Warna Pastel Modern
    private Color bgCard = new Color(240, 248, 241); // Background kartu
    private Color bgIconBox = new Color(220, 240, 225); // Background kotak ikon
    private Color iconColor = new Color(110, 145, 120); // Warna garis ikon
    public CardTransaksi() {
        setOpaque(false);
        // Padding Kiri 80px agar Jlabel tidak menabrak kotak ikon
        setBorder(new EmptyBorder(15, 80, 15, 15)); 
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // 1. Gambar Background Card
        g2.setColor(bgCard);
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
        
        // 2. Gambar Kotak Ikon Kiri
        int iconBoxSize = 54;
        int yBox = (getHeight() - iconBoxSize) / 2; // Otomatis rata tengah
        int xBox = 15;
        g2.setColor(bgIconBox);
        g2.fillRoundRect(xBox, yBox, iconBoxSize, iconBoxSize, 16, 16);
        
        // 3. Gambar Ikon Clipboard
        g2.setColor(iconColor);
        g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int cx = xBox + iconBoxSize / 2;
        int cy = yBox + iconBoxSize / 2;
        
        Path2D clipB = new Path2D.Double();
        int w = 18, h = 24, cw = 8;
        // Bodi Papan
        clipB.moveTo(cx - cw/2, cy - h/2 + 2);
        clipB.lineTo(cx - w/2 + 2, cy - h/2 + 2); 
        clipB.quadTo(cx - w/2, cy - h/2 + 2, cx - w/2, cy - h/2 + 4); 
        clipB.lineTo(cx - w/2, cy + h/2 - 2); 
        clipB.quadTo(cx - w/2, cy + h/2, cx - w/2 + 2, cy + h/2); 
        clipB.lineTo(cx + w/2 - 2, cy + h/2); 
        clipB.quadTo(cx + w/2, cy + h/2, cx + w/2, cy + h/2 - 2); 
        clipB.lineTo(cx + w/2, cy - h/2 + 4); 
        clipB.quadTo(cx + w/2, cy - h/2 + 2, cx + w/2 - 2, cy - h/2 + 2); 
        clipB.lineTo(cx + cw/2, cy - h/2 + 2); 
        g2.draw(clipB);
        // Klip Atas
        g2.drawRoundRect(cx - cw/2, cy - h/2 - 1, cw, 5, 2, 2);
        
        // Garis Teks
        g2.drawLine(cx - w/4, cy, cx + w/4, cy);
        g2.drawLine(cx - w/4, cy + 4, cx + w/4, cy + 4);
        g2.drawLine(cx - w/4, cy + 8, cx + w/4, cy + 8);
        
        g2.dispose();
    }
}