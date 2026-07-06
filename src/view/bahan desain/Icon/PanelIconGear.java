package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconGear extends JPanel {
    
    // Tema warna sama dengan ikon Box sebelumnya (Biru Terang)
    private Color warnaGaris = new Color(133, 178, 153); 
    private float ketebalan = 3f;
    public PanelIconGear() {
        setOpaque(false); // Transparan menyatu dengan background
        setPreferredSize(new Dimension(40, 40));
    }
    // --- PROPERTI NETBEANS ---
    public Color getWarnaGaris() { return warnaGaris; }
    public void setWarnaGaris(Color warnaGaris) { this.warnaGaris = warnaGaris; repaint(); }
    public float getKetebalan() { return ketebalan; }
    public void setKetebalan(float ketebalan) { this.ketebalan = ketebalan; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        
        // Anti-aliasing agar garis lengkung mulus
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(warnaGaris);
        // CAP_ROUND & JOIN_ROUND: Kunci utama yang menyulap bintang menjadi gear membulat!
        g2.setStroke(new BasicStroke(ketebalan, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int size = Math.min(getWidth(), getHeight());
        
        // Jari-jari ujung gerigi luar dan pangkal lekukan dalam
        double outerRadius = size * 0.38;
        double innerRadius = size * 0.24;
        
        // 1. GAMBAR GERIGI GEAR (8 Gigi)
        Path2D gearPath = new Path2D.Double();
        int points = 16; // 8 ujung luar + 8 lekukan dalam
        
        for (int i = 0; i < points; i++) {
            // Menghitung sudut rotasi 360 derajat melingkar
            double angle = i * (Math.PI * 2) / points;
            
            // Logika bergantian: Jika genap titik luar, jika ganjil titik dalam
            double r = (i % 2 == 0) ? outerRadius : innerRadius;
            
            double x = cx + r * Math.cos(angle);
            double y = cy + r * Math.sin(angle);
            
            if (i == 0) {
                gearPath.moveTo(x, y); // Mulai garis
            } else {
                gearPath.lineTo(x, y); // Tarik garis menyambung
            }
        }
        gearPath.closePath(); // Tutup garis awal dan akhir
        g2.draw(gearPath);
        // 2. GAMBAR LUBANG TENGAH (Poros)
        int holeRadius = (int) (size * 0.1);
        g2.drawOval(cx - holeRadius, cy - holeRadius, holeRadius * 2, holeRadius * 2);
        g2.dispose();
    } 
}
