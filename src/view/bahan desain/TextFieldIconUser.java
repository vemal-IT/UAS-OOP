package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

public class TextFieldIconUser extends JTextField {
    
    private int radius = 25;
    private Color warnaBackground = Color.WHITE; 
    
    // Fitur Tulisan Bayangan (Placeholder)
    private String hint = "Masukkan username";
    
    // --- Variabel Animasi Fokus (Klik) ---
    private Color borderColorNormal = new Color(200, 200, 200); // Abu-abu saat diam
    private Color borderColorFocus = new Color(46, 125, 50);    // Hijau saat diklik
    private float alpha = 0f;
    private Timer timer;
    private boolean isFocused = false;
    public TextFieldIconUser() {
        setOpaque(false); 
        setBackground(new Color(0, 0, 0, 0)); 
        setBorder(new EmptyBorder(10, 40, 10, 15)); 
        
        // Mendeteksi saat kursor masuk ke textfield ini
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                startAnimasi();
            }
            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                startAnimasi();
            }
        });
        
        // Timer untuk menjalankan animasi 60 FPS
        timer = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isFocused) {
                    if (alpha < 1f) {
                        alpha += 0.1f;
                        if (alpha > 1f) alpha = 1f;
                    } else { timer.stop(); }
                } else {
                    if (alpha > 0f) {
                        alpha -= 0.1f;
                        if (alpha < 0f) alpha = 0f;
                    } else { timer.stop(); }
                }
                repaint();
            }
        });
    }
    private void startAnimasi() {
        if (!timer.isRunning()) timer.start();
    }
    // --- Properti untuk NetBeans ---
    public int getRadius() { return radius; }
    public void setRadius(int radius) { this.radius = radius; repaint(); }
    public String getHint() { return hint; }
    public void setHint(String hint) { this.hint = hint; repaint(); }
    public Color getWarnaBackground() { return warnaBackground; }
    public void setWarnaBackground(Color c) { this.warnaBackground = c; repaint(); }
    public Color getBorderColorFocus() { return borderColorFocus; }
    public void setBorderColorFocus(Color c) { this.borderColorFocus = c; repaint(); }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 1. Gambar Kotak Melengkung
        g2.setColor(warnaBackground);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        
        // --- LOGIKA ANIMASI WARNA ---
        // Mencampur warna abu-abu ke hijau
        int r = (int) (borderColorNormal.getRed() + (borderColorFocus.getRed() - borderColorNormal.getRed()) * alpha);
        int gr = (int) (borderColorNormal.getGreen() + (borderColorFocus.getGreen() - borderColorNormal.getGreen()) * alpha);
        int b = (int) (borderColorNormal.getBlue() + (borderColorFocus.getBlue() - borderColorNormal.getBlue()) * alpha);
        
        g2.setColor(new Color(r, gr, b));
        
        // Garis akan menebal sedikit saat diklik
        float ketebalan = 1f + (alpha * 0.5f);
        g2.setStroke(new BasicStroke(ketebalan));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, radius, radius);
        
        // 2. Tampilkan teks ketikan user
        super.paintComponent(g);
        // Tampilkan Tulisan Hint jika teks masih kosong
        if (getText().isEmpty()) {
            g2.setColor(new Color(180, 180, 180));
            g2.setFont(getFont());
            int fontY = (getHeight() - g2.getFontMetrics().getHeight()) / 2 + g2.getFontMetrics().getAscent();
            g2.drawString(hint, 40, fontY);
        }
        // 3. Gambar Ikon Orang (Warnanya ikut animasi jadi hijau!)
        int iconR = (int) (150 + (borderColorFocus.getRed() - 150) * alpha);
        int iconG = (int) (150 + (borderColorFocus.getGreen() - 150) * alpha);
        int iconB = (int) (150 + (borderColorFocus.getBlue() - 150) * alpha);
        g2.setColor(new Color(iconR, iconG, iconB));
        
        g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int iconX = 12; 
        int iconY = (getHeight() - 16) / 2; 
        g2.drawOval(iconX + 3, iconY, 8, 8); 
        g2.drawArc(iconX, iconY + 10, 14, 10, 0, 180); 
        g2.dispose();
    }
    
    @Override
    protected void paintBorder(Graphics g) {}
}
