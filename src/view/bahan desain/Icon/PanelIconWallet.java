package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelIconWallet extends JPanel {
    
    // Warna utama dompet (Default: Biru Sangat Gelap)
    private Color warnaDompet = new Color(15, 23, 42); 
    // Warna detail (Default: Biru Terang, samakan dengan background panel Anda!)
    private Color warnaAksen = new Color(133, 178, 153);  
    public PanelIconWallet() {
        setOpaque(false);
        setPreferredSize(new Dimension(40, 40));
    }
    public Color getWarnaDompet() { return warnaDompet; }
    public void setWarnaDompet(Color warnaDompet) { this.warnaDompet = warnaDompet; repaint(); }
    public Color getWarnaAksen() { return warnaAksen; }
    public void setWarnaAksen(Color warnaAksen) { this.warnaAksen = warnaAksen; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int w = (int) (getWidth() * 0.75);
        int h = (int) (getHeight() * 0.65);
        int x = cx - w / 2;
        int y = cy - h / 2;
         // Agar gambar ikon halus (tidak kotak-kotak)
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        /* 1. MENGGAMBAR KOTAK LATAR BELAKANG */
        // Warna background kotak (putih transparan/pudar)
        g2.setColor(new Color(255, 255, 255, 15)); 
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
        // 1. Gambar Bodi Dompet (Kotak Melengkung)
        g2.setColor(warnaDompet);
        g2.fillRoundRect(x, y, w, h, 12, 12);
        // 2. Garis Lipatan (Flap) Dompet
        g2.setColor(warnaAksen);
        g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(x + 5, y + 8, x + w - 12, y + 8);
        // 3. Kancing Dompet
        g2.fillOval(x + w - 16, cy - 3, 7, 7);
        g2.dispose();
    }  
}
