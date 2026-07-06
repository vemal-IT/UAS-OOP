package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPasswordField;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

public class PasswordFieldIconLock extends JPasswordField {
    
    private int radius = 25; 
    private Color warnaBackground = Color.WHITE; 
    private String hint = "Masukkan password";
    
    private Color borderColorNormal = new Color(200, 200, 200); 
    private Color borderColorFocus = new Color(46, 125, 50);    
    private float alpha = 0f;
    private Timer timer;
    private boolean isFocused = false;
    
    private boolean hidePassword = true;
    private char defaultEchoChar;
    public PasswordFieldIconLock() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0)); 
        setBorder(new EmptyBorder(10, 40, 10, 40)); 
        defaultEchoChar = getEchoChar(); 
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getX() >= getWidth() - 35) {
                    hidePassword = !hidePassword;
                    if (hidePassword) { setEchoChar(defaultEchoChar); } 
                    else { setEchoChar((char) 0); }
                    requestFocus(); // Memaksa tetap hijau saat mata diklik
                    repaint(); 
                }
            }
        });
        
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (e.getX() >= getWidth() - 35) setCursor(new Cursor(Cursor.HAND_CURSOR));
                else setCursor(new Cursor(Cursor.TEXT_CURSOR));
            }
        });
        
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true; startAnimasi();
            }
            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false; startAnimasi();
            }
        });
        
        timer = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isFocused) {
                    if (alpha < 1f) { alpha += 0.1f; if (alpha > 1f) alpha = 1f; }
                    else { timer.stop(); }
                } else {
                    if (alpha > 0f) { alpha -= 0.1f; if (alpha < 0f) alpha = 0f; }
                    else { timer.stop(); }
                }
                repaint();
            }
        });
    }
    private void startAnimasi() { if (!timer.isRunning()) timer.start(); }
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
        
        g2.setColor(warnaBackground);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        
        int r = (int) (borderColorNormal.getRed() + (borderColorFocus.getRed() - borderColorNormal.getRed()) * alpha);
        int gr = (int) (borderColorNormal.getGreen() + (borderColorFocus.getGreen() - borderColorNormal.getGreen()) * alpha);
        int b = (int) (borderColorNormal.getBlue() + (borderColorFocus.getBlue() - borderColorNormal.getBlue()) * alpha);
        
        g2.setColor(new Color(r, gr, b));
        float ketebalan = 1f + (alpha * 0.5f);
        g2.setStroke(new BasicStroke(ketebalan));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, radius, radius);
        
        super.paintComponent(g);
        if (String.valueOf(getPassword()).isEmpty()) {
            g2.setColor(new Color(180, 180, 180));
            g2.setFont(getFont());
            int fontY = (getHeight() - g2.getFontMetrics().getHeight()) / 2 + g2.getFontMetrics().getAscent();
            g2.drawString(hint, 40, fontY);
        }
        int iconR = (int) (150 + (borderColorFocus.getRed() - 150) * alpha);
        int iconG = (int) (150 + (borderColorFocus.getGreen() - 150) * alpha);
        int iconB = (int) (150 + (borderColorFocus.getBlue() - 150) * alpha);
        g2.setColor(new Color(iconR, iconG, iconB));
        
        g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int lockX = 12;
        int lockY = (getHeight() - 16) / 2;
        g2.drawRoundRect(lockX, lockY + 7, 14, 10, 4, 4); 
        g2.drawArc(lockX + 3, lockY, 8, 10, 0, 180); 
        g2.drawLine(lockX + 3, lockY + 5, lockX + 3, lockY + 7);
        g2.drawLine(lockX + 11, lockY + 5, lockX + 11, lockY + 7);
        g2.fillOval(lockX + 6, lockY + 11, 2, 2); 
        int eyeX = getWidth() - 28;
        int eyeY = getHeight() / 2;
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawArc(eyeX, eyeY - 6, 16, 12, 0, 180); 
        g2.drawArc(eyeX, eyeY - 6, 16, 12, 180, 180); 
        g2.drawOval(eyeX + 5, eyeY - 3, 6, 6); 
        
        if (hidePassword) g2.drawLine(eyeX - 2, eyeY + 6, eyeX + 18, eyeY - 6);
        g2.dispose();
    }
    
    @Override
    protected void paintBorder(Graphics g) {}
}
