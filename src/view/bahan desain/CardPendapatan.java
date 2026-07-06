package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class CardPendapatan extends JPanel {
    
    private Color bgCard = new Color(240, 248, 241); 
    private Color bgIconBox = new Color(220, 240, 225); 
    private Color iconColor = new Color(110, 145, 120); 
    public CardPendapatan() {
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
        
        // Gambar Ikon Dompet
        g2.setColor(iconColor);
        g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int cx = xBox + iconBoxSize / 2;
        int cy = yBox + iconBoxSize / 2;
        
        int w = 24, h = 18;
        g2.drawRoundRect(cx - w/2, cy - h/2, w, h, 6, 6); // Bodi utama
        
        // Sabuk Dompet (Flap)
        int fw = 8, fh = 10;
        int fx = cx + w/2 - fw/2;
        int fy = cy - fh/2;
        
        // Trik menimpa garis bodi utama dengan warna background kotak
        g2.setColor(bgIconBox); 
        g2.fillRoundRect(fx, fy, fw, fh, 4, 4);
        
        g2.setColor(iconColor); 
        g2.drawRoundRect(fx, fy, fw, fh, 4, 4);
        
        // Kancing dompet
        g2.drawLine(cx + w/2 + 1, cy, cx + w/2 + 1, cy);
        
        // Garis saku
        g2.drawLine(cx - w/2 + 4, cy - h/2 + 5, cx + w/2 - 4, cy - h/2 + 5);
        
        g2.dispose();
    }
}