package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelFormStok extends JPanel {
    
    // Warna background: Biru gelap keabu-abuan (sedikit transparan agar menyatu dengan background utama)
    private Color bgColor = new Color(35, 55, 75, 230); 
    
    // Warna garis tepi (Border)
    private Color borderColor = new Color(80, 110, 130);
    public PanelFormStok() {
        setOpaque(false); // Transparan ujungnya
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Menggambar kotak background membulat
        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);
        
        super.paintComponent(g);
        g2.dispose();
    }
    
    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Menggambar garis tepi membulat (Outline)
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 25, 25);
        
        g2.dispose();
    }  
}
