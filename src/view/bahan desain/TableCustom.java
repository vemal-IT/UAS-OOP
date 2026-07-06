package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

public class TableCustom extends JTable {
    
    public TableCustom() {
        setOpaque(false);
        setBackground(new Color(35, 55, 75)); // Warna biru gelap (Sama dengan PanelFormStok)
        setForeground(Color.WHITE);
        setFont(new Font("SansSerif", Font.PLAIN, 14));
        setRowHeight(45); // Tinggi tiap baris
        setShowHorizontalLines(true); // Garis bawah tabel
        setShowVerticalLines(false); // Sembunyikan garis pinggir
        setGridColor(new Color(80, 110, 130)); // Warna garis
        setIntercellSpacing(new Dimension(0, 0));
        setSelectionBackground(new Color(50, 75, 95)); // Warna saat baris diklik
        
        // Atur style Header (Judul Kolom)
        getTableHeader().setReorderingAllowed(false);
        getTableHeader().setDefaultRenderer(new TableHeaderCustom());
        
        // Atur style Isi Tabel
        setDefaultRenderer(Object.class, new TableCellCustom());
    }
    
    // --- FUNGSI AJAIB UNTUK MENGHILANGKAN BACKGROUND PUTIH SCROLLPANE ---
    public static void applyScrollStyle(JScrollPane scrollPane) {
        scrollPane.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        scrollPane.setBackground(new Color(35, 55, 75));
        scrollPane.getViewport().setBackground(new Color(35, 55, 75));
    }
    
    // --- RENDERER HEADER ---
    private class TableHeaderCustom extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setOpaque(true);
            setBackground(new Color(35, 55, 75)); 
            setForeground(new Color(170, 190, 200)); 
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setBorder(new EmptyBorder(10, 10, 10, 10)); 
            return this;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(new Color(80, 110, 130)); 
            g.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
        }
    }
    
    // --- RENDERER ISI TABEL (EFEK BADGE) ---
    private class TableCellCustom extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setOpaque(true);
            setBorder(new EmptyBorder(0, 10, 0, 10));
            if (isSelected) setBackground(new Color(50, 75, 95));
            else setBackground(new Color(35, 55, 75));
            setForeground(Color.WHITE);
            return this;
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            String text = getText();
            // Tabel akan otomatis menggambar badge membulat jika tulisannya persis seperti ini:
            boolean isBadge = text != null && (text.equals("Tinggi") || text.equals("Tersedia") || text.equals("Cukup") || text.equals("Hampir Habis"));
            
            if (isBadge) {
                g.setColor(getBackground());
                g.fillRect(0, 0, getWidth(), getHeight());
                
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (text.equals("Hampir Habis")) {
                    g2.setColor(new Color(249, 235, 180)); // Kuning
                    g.setColor(new Color(93, 83, 55)); // Teks Gelap
                } else {
                    g2.setColor(new Color(195, 235, 210)); // Hijau
                    g.setColor(new Color(30, 50, 30)); 
                }
                
                // Gambar badge
                int badgeW = g.getFontMetrics().stringWidth(text) + 24;
                int badgeH = 26;
                int y = (getHeight() - badgeH) / 2;
                g2.fillRoundRect(5, y, badgeW, badgeH, 20, 20);
                g2.dispose();
                
                // Print teks
                int textY = (getHeight() - g.getFontMetrics().getHeight()) / 2 + g.getFontMetrics().getAscent();
                g.drawString(text, 17, textY);
            } else {
                super.paintComponent(g);
            }
        }
    }
}