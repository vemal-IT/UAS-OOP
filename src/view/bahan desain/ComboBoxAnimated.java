package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class ComboBoxAnimated<E> extends JComboBox<E> {
    
    private String hint = "Pilihan Utama"; // Teks bawaan saat kosong
    private Color borderColor = new Color(80, 110, 130);
    private Color hoverColor = new Color(170, 210, 230); 
    private Color textColor = new Color(180, 200, 210);
    
    private float animAlpha = 0f;
    private Timer animator;
    private boolean isHoverOrFocus = false;
    public ComboBoxAnimated() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));
        setForeground(textColor);
        setFont(new Font("SansSerif", Font.PLAIN, 13));
        setBorder(new EmptyBorder(5, 15, 5, 10)); 
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (index == -1) {
                    setOpaque(false); 
                } else {
                    setOpaque(true); 
                    if (isSelected) setBackground(new Color(50, 75, 95));
                    else setBackground(new Color(35, 55, 75));
                }
                setForeground(textColor);
                return this;
            }
        });
        setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = new JButton();
                button.setContentAreaFilled(false);
                button.setBorderPainted(false);
                button.setFocusPainted(false);
                button.setPreferredSize(new Dimension(30, 30));
                
                button.setIcon(new Icon() {
                    @Override
                    public void paintIcon(Component c, Graphics g, int x, int y) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(getAnimatedColor()); 
                        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                        
                        int cx = x + 10, cy = y + 12;
                        g2.drawLine(cx - 5, cy - 2, cx, cy + 3);
                        g2.drawLine(cx, cy + 3, cx + 5, cy - 2);
                        g2.dispose();
                    }
                    @Override public int getIconWidth() { return 20; }
                    @Override public int getIconHeight() { return 20; }
                });
                
                button.addMouseListener(new MouseAdapter() {
                    @Override public void mouseEntered(MouseEvent e) { setHover(true); }
                    @Override public void mouseExited(MouseEvent e) { 
                        if (!hasFocus()) setHover(false); 
                    }
                });
                return button;
            }
            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {}
        });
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
            @Override public void mouseEntered(MouseEvent e) { setHover(true); }
            @Override public void mouseExited(MouseEvent e) { 
                if (!hasFocus()) setHover(false); 
            }
        });
        
        addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { setHover(true); }
            @Override public void focusLost(FocusEvent e) { setHover(false); }
        });
    }
    public String getHint() { return hint; }
    public void setHint(String hint) { this.hint = hint; repaint(); }
    @Override
    public boolean isOpaque() { return false; }
    
    private void setHover(boolean hover) {
        if (isHoverOrFocus != hover) {
            isHoverOrFocus = hover;
            animator.start();
        }
    }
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
        
        // --- LOGIKA HINT (PLACEHOLDER) ---
        // Jika kotak kosong (Item dihapus dari model), maka gambar teks Hint
        Object selected = getSelectedItem();
        if ((selected == null || selected.toString().isEmpty()) && hint != null) {
            g2.setColor(new Color(130, 140, 130)); // Warna abu-abu pudar
            FontMetrics fm = g2.getFontMetrics();
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(hint, 15, y); 
        }
        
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