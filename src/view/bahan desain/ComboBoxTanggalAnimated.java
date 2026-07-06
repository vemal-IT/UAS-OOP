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

public class ComboBoxTanggalAnimated<E> extends JComboBox<E> {
    
    private String hint = "Pilih Tanggal"; // Bisa diganti lewat jendela Properties NetBeans
    private Color borderColor = new Color(80, 110, 130);
    private Color hoverColor = new Color(170, 210, 230); 
    private Color textColor = new Color(180, 200, 210);
    
    private float animAlpha = 0f;
    private Timer animator;
    private boolean isHoverOrFocus = false;
    public ComboBoxTanggalAnimated() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));
        setForeground(textColor);
        setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        // Padding Kiri 40 karena ada ikon kalender di kiri
        setBorder(new EmptyBorder(5, 40, 5, 10)); 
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
        // Modifikasi Panah Kanan (Chevron)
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
    // Method Getter dan Setter agar properti 'hint' muncul di NetBeans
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
        
        // Background kotak
        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
        
        super.paintComponent(g); 
        
        // --- LOGIKA MENGGAMBAR HINT ---
        Object selected = getSelectedItem();
        if ((selected == null || selected.toString().isEmpty()) && hint != null) {
            g2.setColor(new Color(130, 140, 130)); 
            FontMetrics fm = g2.getFontMetrics();
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(hint, 40, y); // x = 40 (Sesuai dengan area kosong setelah ikon)
        }
        // --- MENGGAMBAR IKON KALENDER (DI KIRI) ---
        g2.setColor(getAnimatedColor()); // Ikon ikut bersinar
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int cxLeft = 20; 
        int cy = getHeight() / 2;
        int calW = 16, calH = 14;
        
        g2.drawRoundRect(cxLeft - calW/2, cy - calH/2, calW, calH, 3, 3);
        g2.drawLine(cxLeft - calW/2 + 4, cy - calH/2 - 2, cxLeft - calW/2 + 4, cy - calH/2 + 2);
        g2.drawLine(cxLeft + calW/2 - 4, cy - calH/2 - 2, cxLeft + calW/2 - 4, cy - calH/2 + 2);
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