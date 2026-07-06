package view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelCardLogin extends JPanel {
    
    // Nilai default lengkungan (50 sangat mirip dengan screenshot Anda)
    private int radius = 50; 
    public PanelCardLogin() {
        setOpaque(false); // Wajib agar sudut kotak bawaan Java tidak menutupi lengkungan
        setBackground(Color.WHITE); // Default warna putih
    }
    // ---------------------------------------------------------
    // Dua method di bawah ini adalah "Sihir" agar opsi Radius 
    // muncul di jendela Properties NetBeans Anda!
    // ---------------------------------------------------------
    public int getRadius() {
        return radius;
    }
    public void setRadius(int radius) {
        this.radius = radius;
        repaint(); // Langsung update tampilan saat angka diubah
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        
        // Anti-aliasing agar lengkungannya mulus (tidak bergerigi)
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Menggambar kotak melengkung sesuai warna background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        
        super.paintComponent(g); 
        g2.dispose();
    }
}
