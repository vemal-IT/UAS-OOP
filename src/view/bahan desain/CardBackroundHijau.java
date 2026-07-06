package view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class CardBackroundHijau extends JPanel {
    
    // Warna background kartu (Hijau pastel super muda)
    private Color bgCard = new Color(240, 248, 241); 
    public CardBackroundHijau() {
        // Membuat background bawaan transparan agar sudut melengkung terlihat
        setOpaque(false); 
        
        // Memberikan jarak aman di semua sisi (Atas, Kiri, Bawah, Kanan)
        // agar komponen (JLabel, dll) yang dimasukkan tidak menabrak tepi kartu
        setBorder(new EmptyBorder(15, 15, 15, 15)); 
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Hanya menggambar Background melengkung
        g2.setColor(bgCard);
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
        
        g2.dispose();
    }
}
