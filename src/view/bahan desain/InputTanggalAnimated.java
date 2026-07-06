package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

public class InputTanggalAnimated extends JTextField {
    
    private String hint = "Pilih Tanggal"; 
    private Color borderColor = new Color(80, 110, 130); 
    private Color hoverColor = new Color(170, 210, 230); 
    
    private float animAlpha = 0f;
    private Timer animator;
    private boolean isHoverOrFocus = false;
    public InputTanggalAnimated() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0)); 
        // Jarak teks: Kiri 40 (untuk tempat ikon kalender), Kanan 10
        setBorder(new EmptyBorder(5, 40, 5, 10)); 
        setForeground(Color.WHITE);
        setCaretColor(Color.WHITE);
        setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        animator = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isHoverOrFocus) {
                    animAlpha += 0.1f;
                    if (animAlpha >= 1f) { animAlpha = 1f; animator.stop(); }
                } else {
                    animAlpha -= 0.1f;
                    if (animAlpha <= 0f) { animAlpha = 0f; animator.stop(); }
                }
                repaint();
            }
        });
        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { isHoverOrFocus = true; animator.start(); }
            @Override public void mouseExited(MouseEvent e) { 
                if (!hasFocus()) { isHoverOrFocus = false; animator.start(); }
            }
        });
        
        addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { isHoverOrFocus = true; animator.start(); }
            @Override public void focusLost(FocusEvent e) { isHoverOrFocus = false; animator.start(); }
        });
    }
    public String getHint() { return hint; }
    public void setHint(String hint) { this.hint = hint; repaint(); }
    @Override
    public boolean isOpaque() { return false; } 
    private Color getAnimatedColor() {
        int r = (int)(borderColor.getRed() + (hoverColor.getRed() - borderColor.getRed()) * animAlpha);
        int g = (int)(borderColor.getGreen() + (hoverColor.getGreen() - borderColor.getGreen()) * animAlpha);
        int b = (int)(borderColor.getBlue() + (hoverColor.getBlue() - borderColor.getBlue()) * animAlpha);
        return new Color(r, g, b);
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
        
        super.paintComponent(g);
        
        if (getText().isEmpty() && hint != null && !hint.isEmpty()) {
            g2.setColor(new Color(130, 140, 130));
            FontMetrics fm = g.getFontMetrics();
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(hint, 40, y); // Geser teks bayangan ke kanan (40)
        }
        
        g2.setColor(getAnimatedColor()); 
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        // MENGGAMBAR IKON KALENDER (Di Sebelah KIRI)
        int cxLeft = 20; // 20px dari ujung kiri
        int cy = getHeight() / 2;
        int calW = 16, calH = 14;
        
        g2.drawRoundRect(cxLeft - calW/2, cy - calH/2, calW, calH, 3, 3);
        
        // Pengait
        g2.drawLine(cxLeft - calW/2 + 4, cy - calH/2 - 2, cxLeft - calW/2 + 4, cy - calH/2 + 2);
        g2.drawLine(cxLeft + calW/2 - 4, cy - calH/2 - 2, cxLeft + calW/2 - 4, cy - calH/2 + 2);
        
        // Garis pemisah kepala
        g2.drawLine(cxLeft - calW/2, cy - calH/2 + 5, cxLeft + calW/2, cy - calH/2 + 5);
        
        g2.dispose();
    }
    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getAnimatedColor()); 
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 15, 15);
        g2.dispose();
    }
}