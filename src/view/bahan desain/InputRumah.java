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

public class InputRumah extends JTextField {
    
    private String hint = "Alamat Lengkap";
    
    // Tema Terang
    private Color borderColor = new Color(200, 210, 220); 
    private Color focusColor = new Color(100, 160, 210);  
    private boolean isFocused = false;
    
    public InputRumah() {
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
        
        // Ikon Rumah
        g2.setColor(isFocused ? focusColor : borderColor); 
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int size = 18; 
        int cx = 20, cy = getHeight() / 2;
        int w = (int)(size * 0.75);
        int h = (int)(size * 0.75);
        Path2D roof = new Path2D.Double();
        int eave = (int)(size * 0.05); 
        roof.moveTo(cx - w/2 - eave, cy); 
        roof.lineTo(cx, cy - h/2); 
        roof.lineTo(cx + w/2 + eave, cy); 
        g2.draw(roof);
        int inset = (int)(w * 0.15); 
        Path2D walls = new Path2D.Double();
        walls.moveTo(cx - w/2 + inset, cy - inset); 
        walls.lineTo(cx - w/2 + inset, cy + h/2); 
        walls.lineTo(cx + w/2 - inset, cy + h/2); 
        walls.lineTo(cx + w/2 - inset, cy - inset); 
        g2.draw(walls);
        int doorW = (int)(w * 0.25);
        int doorH = (int)(h * 0.35);
        Path2D door = new Path2D.Double();
        door.moveTo(cx - doorW/2, cy + h/2); 
        door.lineTo(cx - doorW/2, cy + h/2 - doorH); 
        door.lineTo(cx + doorW/2, cy + h/2 - doorH); 
        door.lineTo(cx + doorW/2, cy + h/2); 
        g2.draw(door);
        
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