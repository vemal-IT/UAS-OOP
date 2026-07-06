package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;


public class CardStokDeterjen extends JPanel {
    
    // Tema Warna Mint Green (Sama dengan Kartu Pertama)
    private Color colorBg = new Color(225, 245, 232);       
    private Color colorIconBg = new Color(195, 235, 210);   
    private Color colorIcon = new Color(85, 120, 95);       
    
    public CardStokDeterjen() {
        setOpaque(false); 
        setPreferredSize(new Dimension(240, 90)); 
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        // Penting agar JLabel di dalamnya bisa terlihat
        super.paintComponent(g); 
        Graphics2D g2 = (Graphics2D) g.create();
        
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 1. GAMBAR BACKGROUND KARTU HIJAU
        g2.setColor(colorBg);
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);
        
        // 2. GAMBAR KOTAK BACKGROUND IKON
        int pad = 15; 
        int iconBgSize = getHeight() - (pad * 2);
        g2.setColor(colorIconBg);
        g2.fillRoundRect(pad, pad, iconBgSize, iconBgSize, 20, 20);
        
        // 3. GAMBAR IKON BOTOL (Tanpa Segitiga Peringatan)
        g2.setColor(colorIcon);
        g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int icx = pad + iconBgSize / 2;
        int icy = pad + iconBgSize / 2;
        int bw = (int)(iconBgSize * 0.45);
        int bh = (int)(iconBgSize * 0.6);
        int bx = icx - bw/2;
        int by = icy - bh/2 + 2; 
        int arc = 8;
        
        // Bodi botol melengkung
        Path2D botol = new Path2D.Double();
        botol.moveTo(bx, by + bh - arc);
        botol.quadTo(bx, by + bh, bx + arc, by + bh); 
        botol.lineTo(bx + bw - arc, by + bh);
        botol.quadTo(bx + bw, by + bh, bx + bw, by + bh - arc); 
        botol.lineTo(bx + bw, by + arc*2);
        botol.quadTo(bx + bw, by + arc, bx + bw - arc, by + arc/2); 
        botol.lineTo(icx + 4, by); 
        botol.lineTo(icx - 4, by); 
        botol.lineTo(bx + arc, by + arc/2); 
        botol.quadTo(bx, by + arc, bx, by + arc*2); 
        botol.closePath();
        g2.draw(botol);
        
        // Tutup botol bergaris
        g2.drawRoundRect(icx - 5, by - 6, 10, 6, 2, 2);
        g2.drawLine(icx - 6, by - 2, icx + 6, by - 2); 
        
        // Bolongan gagang botol di sebelah kanan
        g2.drawOval(bx + bw - 11, icy - 4, 5, 12);
        
        g2.dispose();
    } 
}
