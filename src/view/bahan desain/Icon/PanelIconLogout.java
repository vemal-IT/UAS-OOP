package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PanelIconLogout extends JPanel {
    // Warna default putih
    private Color iconColor = new Color(133, 178, 153); 
    public PanelIconLogout() {
        setOpaque(false); // Transparan agar menyatu dengan background
    }
    public Color getIconColor() { return iconColor; }
    public void setIconColor(Color iconColor) { this.iconColor = iconColor; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        // Anti-aliasing agar lengkungan pintu super mulus
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int size = Math.min(getWidth(), getHeight());
        g2.setColor(iconColor);
        
        // Ketebalan garis otomatis menyesuaikan ukuran (10% dari ukuran panel)
        float strokeThick = size * 0.1f;
        g2.setStroke(new BasicStroke(strokeThick, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        // Dimensi kotak (pintu)
        int boxW = (int) (size * 0.5);
        int boxH = (int) (size * 0.6);
        int left = cx - boxW / 2;
        int top = cy - boxH / 2;
        int bottom = cy + boxH / 2;
        int right = cx + boxW / 4;
        int arc = (int) (size * 0.15); // Tingkat kelengkungan sudut
        // 1. MENGGAMBAR PINTU (Kotak yang terbuka di sisi kanan)
        Path2D door = new Path2D.Double();
        door.moveTo(right, top); // Mulai dari kanan atas
        door.lineTo(left + arc, top); // Tarik ke kiri
        door.quadTo(left, top, left, top + arc); // Belok melengkung ke bawah
        door.lineTo(left, bottom - arc); // Tarik ke bawah
        door.quadTo(left, bottom, left + arc, bottom); // Belok melengkung ke kanan
        door.lineTo(right, bottom); // Tarik ke kanan bawah
        g2.draw(door);
        // 2. MENGGAMBAR PANAH KELUAR
        int arrowStartX = cx - boxW / 5;
        int arrowEndX = cx + boxW / 2 + (int)(size * 0.1);
        int arrowHeadSize = (int) (size * 0.18);
        // Batang panah
        g2.drawLine(arrowStartX, cy, arrowEndX, cy);
        // Kepala panah (Menggunakan Path2D agar sambungan ujungnya membulat sempurna)
        Path2D arrow = new Path2D.Double();
        arrow.moveTo(arrowEndX - arrowHeadSize, cy - arrowHeadSize); // Titik atas
        arrow.lineTo(arrowEndX, cy); // Titik moncong
        arrow.lineTo(arrowEndX - arrowHeadSize, cy + arrowHeadSize); // Titik bawah
        g2.draw(arrow);
        g2.dispose();
    }  
}
