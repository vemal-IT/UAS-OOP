package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.Path2D;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class InputTelepon extends JTextField {
    
    private String hint = "Nomor Telepon";
    
    // Tema Terang
    private Color borderColor = new Color(200, 210, 220); // Border abu-abu muda
    private Color focusColor = new Color(100, 160, 210);  // Biru terang saat diklik
    private boolean isFocused = false;
    
    public InputTelepon() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0)); 
        setBorder(new EmptyBorder(5, 40, 5, 10)); 
        
        setForeground(new Color(60, 60, 60)); // Teks Gelap
        setCaretColor(new Color(60, 60, 60));
        setFont(new Font("SansSerif", Font.PLAIN, 13));
        // Berubah warna secara instan saat diklik
        addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { isFocused = true; repaint(); }
            @Override public void focusLost(FocusEvent e) { isFocused = false; repaint(); }
        });
    }
    public String getHint() { return hint; }
    public void setHint(String hint) { this.hint = hint; repaint(); }
    @Override
    public boolean isOpaque() { return false; } 
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Background Putih Solid
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
        
        super.paintComponent(g);
        
        // Teks Placeholder
        if (getText().isEmpty() && hint != null && !hint.isEmpty()) {
            g2.setColor(new Color(160, 160, 160)); 
            FontMetrics fm = g.getFontMetrics();
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(hint, 40, y);
        }
        
        // Ikon Telepon
        g2.setColor(isFocused ? focusColor : borderColor); // Ganti warna langsung
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int size = 18; 
        int cx = 20, cy = getHeight() / 2;
        float scale = size / 24f; 
        float dx = cx - (12.5f * scale); 
        float dy = cy - (12.75f * scale); 
        Path2D p = new Path2D.Double();
        p.moveTo(dx + 6.5 * scale, dy + 3 * scale);
        p.curveTo(dx + 7.5 * scale, dy + 3 * scale, dx + 8.5 * scale, dy + 3.5 * scale, dx + 9 * scale, dy + 4.5 * scale);
        p.lineTo(dx + 10.5 * scale, dy + 7.5 * scale);
        p.curveTo(dx + 11 * scale, dy + 8.5 * scale, dx + 10.5 * scale, dy + 9.5 * scale, dx + 9.5 * scale, dy + 10 * scale);
        p.lineTo(dx + 8.5 * scale, dy + 10.5 * scale);
        p.curveTo(dx + 9.5 * scale, dy + 13.5 * scale, dx + 11.5 * scale, dy + 15.5 * scale, dx + 14.5 * scale, dy + 16.5 * scale);
        p.lineTo(dx + 15 * scale, dy + 15.5 * scale);
        p.curveTo(dx + 15.5 * scale, dy + 14.5 * scale, dx + 16.5 * scale, dy + 14 * scale, dx + 17.5 * scale, dy + 14.5 * scale);
        p.lineTo(dx + 20.5 * scale, dy + 16 * scale);
        p.curveTo(dx + 21.5 * scale, dy + 16.5 * scale, dx + 22 * scale, dy + 17.5 * scale, dx + 22 * scale, dy + 18.5 * scale);
        p.lineTo(dx + 22 * scale, dy + 20.5 * scale);
        p.curveTo(dx + 22 * scale, dy + 22 * scale, dx + 20.5 * scale, dy + 22.5 * scale, dx + 19.5 * scale, dy + 22.5 * scale);
        p.curveTo(dx + 10 * scale, dy + 22 * scale, dx + 3 * scale, dy + 15 * scale, dx + 3 * scale, dy + 5.5 * scale);
        p.curveTo(dx + 3 * scale, dy + 4.5 * scale, dx + 3.5 * scale, dy + 3 * scale, dx + 5 * scale, dy + 3 * scale);
        p.closePath();
        
        g2.draw(p);
        g2.dispose();
    }
    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(isFocused ? focusColor : borderColor); 
        g2.setStroke(new BasicStroke(isFocused ? 1.5f : 1.2f)); 
        g2.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 15, 15);
        g2.dispose();
    }
}