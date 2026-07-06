package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;


public class PanelIconStruk extends JPanel {
    
    // Warna default putih
    private Color iconColor = new Color(133, 178, 153); 
    
    public PanelIconStruk() { setOpaque(false); }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int size = Math.min(getWidth(), getHeight());
        
        g2.setColor(iconColor);
        // Garis sedikit lebih tipis (0.08) agar garis tulisan di dalamnya tidak bertabrakan
        g2.setStroke(new BasicStroke(size * 0.08f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        // Dimensi kertas struk
        int w = (int)(size * 0.45);
        int h = (int)(size * 0.6);
        int left = cx - w/2;
        int right = cx + w/2;
        int top = cy - h/2;
        int bottom = cy + h/2;
        int arc = (int)(size * 0.08); // Kelengkungan di sudut atas saja
        // 1. MENGGAMBAR KERANGKA KERTAS
        Path2D receipt = new Path2D.Double();
        receipt.moveTo(left, bottom);
        receipt.lineTo(left, top + arc);
        receipt.quadTo(left, top, left + arc, top); // Sudut melengkung kiri-atas
        receipt.lineTo(right - arc, top);
        receipt.quadTo(right, top, right, top + arc); // Sudut melengkung kanan-atas
        receipt.lineTo(right, bottom);
        // Efek sobekan kertas (Zig-zag) di ujung bawah
        int zigzags = 3; // Jumlah gerigi
        float step = (float) w / zigzags;
        float zigHeight = step * 0.45f; // Tinggi gerigi
        
        for (int i = 0; i < zigzags; i++) {
            float curX = right - (i * step);
            // Tarik garis miring ke atas
            receipt.lineTo(curX - step/2, bottom - zigHeight);
            // Tarik garis miring ke bawah
            receipt.lineTo(curX - step, bottom);
        }
        g2.draw(receipt);
        // 2. MENGGAMBAR TEKS/DAFTAR BELANJA DI DALAM STRUK
        int lineLeft = left + (int)(w * 0.25);
        int lineRight = right - (int)(w * 0.25);
        
        // Baris 1
        int y1 = top + (int)(h * 0.3);
        g2.drawLine(lineLeft, y1, lineRight, y1);
        
        // Baris 2
        int y2 = top + (int)(h * 0.5);
        g2.drawLine(lineLeft, y2, lineRight, y2);
        
        // Baris 3 (Lebih pendek, melambangkan Total/Harga)
        int y3 = top + (int)(h * 0.7);
        g2.drawLine(lineLeft, y3, left + (int)(w * 0.5), y3);
        g2.dispose();
    } 
}
