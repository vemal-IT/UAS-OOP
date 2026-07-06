package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class CardStokBahan extends JPanel {
    
    // Tema Warna Mint Green
    private Color colorBg = new Color(225, 245, 232);       
    private Color colorIconBg = new Color(195, 235, 210);   
    private Color colorIcon = new Color(85, 120, 95);       
    
    public CardStokBahan() {
        setOpaque(false); 
        setPreferredSize(new Dimension(240, 90)); 
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        // PENTING: super.paintComponent akan menampilkan komponen bawaan (seperti JLabel) yang ada di dalamnya
        super.paintComponent(g); 
        Graphics2D g2 = (Graphics2D) g.create();
        
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 1. GAMBAR BACKGROUND KARTU 
        g2.setColor(colorBg);
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);
        
        // 2. GAMBAR BACKGROUND IKON KOTAK
        int pad = 15; 
        int iconBgSize = getHeight() - (pad * 2);
        g2.setColor(colorIconBg);
        g2.fillRoundRect(pad, pad, iconBgSize, iconBgSize, 20, 20);
        
        // 3. GAMBAR IKON KOTAK 3D (Tanpa Teks)
        g2.setColor(colorIcon);
        g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int icx = pad + iconBgSize / 2;
        int icy = pad + iconBgSize / 2;
        int r = (int)(iconBgSize * 0.35); 
        int dx = (int)(r * 0.866);
        int dy = (int)(r * 0.5);
        
        int[] px = {icx, icx + dx, icx + dx, icx, icx - dx, icx - dx};
        int[] py = {icy - r, icy - dy, icy + dy, icy + r, icy + dy, icy - dy};
        g2.drawPolygon(px, py, 6);
        
        g2.drawLine(icx, icy, icx, icy + r); 
        g2.drawLine(icx, icy, icx - dx, icy - dy); 
        g2.drawLine(icx, icy, icx + dx, icy - dy); 
        
        g2.drawLine(icx + dx/2, icy - dy/2, icx - dx/2, icy - (r + dy)/2);
        g2.drawRect(icx + (int)(dx*0.3), icy + (int)(r*0.25), (int)(dx*0.25), (int)(r*0.3));
        
        g2.dispose();
    }
}
