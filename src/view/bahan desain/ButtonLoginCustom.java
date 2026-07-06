package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.Timer;

public class ButtonLoginCustom extends JButton {
    private boolean isHovering;
    private Color colorNormal;
    private Color colorHover;
    private Color colorClick;
    private int radius = 25;
    
    // Variabel untuk Animasi Fade
    private float alpha = 0f;
    private Timer timer;
    public ButtonLoginCustom() {
        // --- PENGATURAN WARNA DEFAULT (Bisa diubah di Properties) ---
        colorNormal = new Color(30, 41, 59);      // Biru Gelap (Normal)
        colorHover = new Color(51, 65, 85);       // Biru Sedikit Terang (Saat Disorot)
        colorClick = new Color(15, 23, 42);       // Biru Sangat Gelap (Saat Diklik)
        
        // Membersihkan gaya bawaan tombol jadul OS
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        
        // Mengubah kursor jadi tangan
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // --- LOGIKA ANIMASI & KLIK ---
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent me) {
                isHovering = true;
                startAnimasi();
            }
            @Override
            public void mouseExited(MouseEvent me) {
                isHovering = false;
                startAnimasi();
            }
        });
        
        // Timer Animasi (Berjalan 60 Frame Per Second agar mulus)
        timer = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                if (isHovering) {
                    if (alpha < 1f) {
                        alpha += 0.1f; // Kecepatan transisi
                        if (alpha > 1f) alpha = 1f;
                    } else {
                        timer.stop();
                    }
                } else {
                    if (alpha > 0f) {
                        alpha -= 0.1f;
                        if (alpha < 0f) alpha = 0f;
                    } else {
                        timer.stop();
                    }
                }
                repaint(); // Gambar ulang frame per frame
            }
        });
    }
    private void startAnimasi() {
        if (!timer.isRunning()) {
            timer.start();
        }
    }
    // --- PROPERTI UNTUK NETBEANS (Bisa diubah tanpa ngoding) ---
    public int getRadius() { return radius; }
    public void setRadius(int radius) { this.radius = radius; repaint(); }
    public Color getColorNormal() { return colorNormal; }
    public void setColorNormal(Color colorNormal) { this.colorNormal = colorNormal; repaint(); }
    public Color getColorHover() { return colorHover; }
    public void setColorHover(Color colorHover) { this.colorHover = colorHover; repaint(); }
    public Color getColorClick() { return colorClick; }
    public void setColorClick(Color colorClick) { this.colorClick = colorClick; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Rumus Campuran Warna Animasi (Interpolasi Fade)
        int r = (int) (colorNormal.getRed() + (colorHover.getRed() - colorNormal.getRed()) * alpha);
        int gr = (int) (colorNormal.getGreen() + (colorHover.getGreen() - colorNormal.getGreen()) * alpha);
        int b = (int) (colorNormal.getBlue() + (colorHover.getBlue() - colorNormal.getBlue()) * alpha);
        
        // Cek apakah tombol sedang di-klik/ditekan
        if (getModel().isPressed()) {
            g2.setColor(colorClick);
        } else {
            g2.setColor(new Color(r, gr, b));
        }
        // Gambar bentuk tombol melengkung
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
        
        // Tampilkan Teks Tombol (Aman, ditaruh paling akhir)
        super.paintComponent(g);
    } 
}
