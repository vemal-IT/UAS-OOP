package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

public class ButtonSimpan extends JButton {
    
    private Color colorNormal = new Color(195, 230, 205); 
    private Color colorHover = new Color(175, 210, 185);
    private Color colorPressed = new Color(155, 190, 165);
    
    private boolean isHover = false;
    private boolean isPressed = false;
    
    public ButtonSimpan() {
        setText("Simpan Stok");
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setForeground(new Color(30, 50, 30));
        setFont(new Font("SansSerif", Font.BOLD, 14));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { isHover = true; repaint(); }
            @Override
            public void mouseExited(MouseEvent e) { isHover = false; repaint(); }
            @Override
            public void mousePressed(MouseEvent e) { isPressed = true; repaint(); }
            @Override
            public void mouseReleased(MouseEvent e) { isPressed = false; repaint(); }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        if (isPressed) g2.setColor(colorPressed);
        else if (isHover) g2.setColor(colorHover);
        else g2.setColor(colorNormal);
        
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        super.paintComponent(g);
        g2.dispose();
    } 
}
