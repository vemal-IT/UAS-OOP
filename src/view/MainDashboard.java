/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author nogit
 */
import controller.TransaksiController;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
public class MainDashboard extends javax.swing.JFrame {
    private final int MAX_WIDTH = 200;
    private final int MIN_WIDTH = 60;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainDashboard.class.getName());
    private int currentPage = 0;
    private final int LIMIT = 10;
    private String noNotaDashboardTerpilih = "";
    private final controller.TransaksiController transaksiController = new controller.TransaksiController();
    private final controller.InventarisController inventarisController = new controller.InventarisController();
    
    /**
     * Creates new form MainDashboard
     */
    public MainDashboard() {
    // 1. Inisialisasi bawaan NetBeans (Wajib paling atas)
    initComponents();
    
    if (tableCustom1 != null && jScrollPane2 != null) {
        tableCustom1.applyScrollStyle(jScrollPane2);
    }
    
    // 2. Set panelKonten menjadi CardLayout murni
    panelKonten.setLayout(new java.awt.CardLayout());
    
    // 3. Daftarkan backgroundPanel secara normal (karena sudah punya gap bawaan 386px)
    panelKonten.add(backgroundPanel, "dashboard");
    
    // 4. BUNGKUS sub-panel lain dengan margin otomatis agar bergeser rapi ke kanan sidebar
    panelKonten.add(buatBungkusMargin(new PanelTransaksi()), "transaksi");
    panelKonten.add(buatBungkusMargin(new PanelInventaris()), "inventaris");
    panelKonten.add(buatBungkusMargin(new PanelDataPelanggan()), "pelanggan");
    panelKonten.add(buatBungkusMargin(new PanelSetting()), "setting");
    
    // 5. KUNCI SIDEBAR STATIS: Pastikan selalu menyala dan berada di paling depan
    panelSidebar.setVisible(true);
    this.getContentPane().setComponentZOrder(panelSidebar, 0);
    this.getContentPane().setComponentZOrder(panelKonten, 1);
    
    // 6. Tampilkan halaman dashboard statistik saat pertama dibuka
    showPanel("dashboard");
    
    muatDataDashboardOtomatis();
}
    
    
    private void muatDataDashboardOtomatis() {
    double[] dataStats = transaksiController.dapatkanStatistikTransaksi();
    
    // Perbaikan: Gunakan tipe data model yang benar
    java.util.ArrayList<model.InventarisBarang> listStok = inventarisController.dapatkanStatusStokGlobal();
    
    int totalStokBahan = 0;
    for (model.InventarisBarang barang : listStok) {
        totalStokBahan += barang.getJumlahStok(); // Menggunakan getter
    }
    
    lblPendapatan.setText("Rp " + (int)dataStats[1]);
    lblPesanan.setText((int)dataStats[2] + " Pesanan");
    lblTotalStok.setText(totalStokBahan + " Unit");
    
    loadTableData();
}

// Fungsi Helper Instan untuk menggeser sub-panel agar tidak tertutup sidebar
private javax.swing.JPanel buatBungkusMargin(javax.swing.JPanel panelAsli) {
    javax.swing.JPanel bungkus = new javax.swing.JPanel(new java.awt.BorderLayout());
    bungkus.setOpaque(false); // Agar background premium Anda tetap terlihat
    bungkus.add(javax.swing.Box.createHorizontalStrut(370), java.awt.BorderLayout.WEST); // Beri ruang kosong 370px (lebar sidebar)
    bungkus.add(panelAsli, java.awt.BorderLayout.CENTER); // Letakkan panel asli di sisanya
    return bungkus;
    }
    
    public void showPanel(String panelName) {
  System.out.println("[Router Visual] Berpindah ke: " + panelName);
    java.awt.CardLayout cl = (java.awt.CardLayout) panelKonten.getLayout();
    cl.show(panelKonten, panelName);
    
    // KUNCI PARALEL: Paksa sidebar untuk selalu naik kembali ke lapisan terdepan setelah ganti kartu
    this.getContentPane().setComponentZOrder(panelSidebar, 0);
    
    // Segarkan kanvas frame utama secara total
    this.getContentPane().revalidate();
    this.getContentPane().repaint();
    }
    
    
    public void aturSesiDanHakAkses(String role, String username) {
    lblSelamatDatang.setText("Selamat Datang : " + username);
    
    double[] dataStats = transaksiController.dapatkanStatistikTransaksi();
    
    // Perbaikan: Gunakan tipe data model yang benar
    java.util.ArrayList<model.InventarisBarang> listStok = inventarisController.dapatkanStatusStokGlobal();
    
    int totalStokBahan = 0;
    for (model.InventarisBarang barang : listStok) {
        totalStokBahan += barang.getJumlahStok();
    }

    // 2. Otoritas Tampilan & Pengisian Nilai Dinamis
    if (role.equalsIgnoreCase("Admin")) {
        int omzet = (int) dataStats[1];
        lblPendapatan.setText("Rp " + omzet);
        
        panelIconGear4.setVisible(true);
        jLabel10.setVisible(true);
    } else {
        lblPendapatan.setText("Data Dikunci");
        
        panelIconGear4.setVisible(false);
        jLabel10.setVisible(false);
    }

    // 3. Update Pesanan & Stok (Muncul untuk semua role)
    int pesananProses = (int) dataStats[2];
    lblPesanan.setText(pesananProses + " Pesanan");
    lblTotalStok.setText(totalStokBahan + " Unit");

    // 4. Force Refresh
    this.revalidate();
    this.repaint();
}

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelSidebar = new view.PanelKiriPremium();
        panelIconWallet5 = new view.PanelIconWallet();
        panelIconLaundry2 = new view.PanelIconLaundry();
        panelIconUser4 = new view.PanelIconUser();
        panelIconBox4 = new view.PanelIconBox();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        panelIconGear4 = new view.PanelIconGear();
        panelIconLogout4 = new view.PanelIconLogout();
        panelIconRumah1 = new view.PanelIconRumah();
        jLabel11 = new javax.swing.JLabel();
        panelKonten = new javax.swing.JPanel();
        backgroundPanel = new view.PanelKananPremium();
        lblSelamatDatang = new javax.swing.JLabel();
        panelTabel = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableCustom1 = new view.TableCustom();
        panelIconPanahKanan1 = new view.PanelIconPanahKanan();
        panelIconPanahKiri1 = new view.PanelIconPanahKiri();
        panelIconCreate1 = new view.PanelIconCreate();
        cardPendapatan1 = new view.CardPendapatan();
        lblPendapatan = new javax.swing.JLabel();
        cardPesanan1 = new view.CardPesanan();
        lblPesanan = new javax.swing.JLabel();
        cardStokBahan4 = new view.CardStokBahan();
        lblTotalStok = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1280, 720));
        setMinimumSize(new java.awt.Dimension(1280, 720));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelSidebar.setBackground(new java.awt.Color(30, 58, 82));

        panelIconWallet5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconWallet5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconWallet5Layout = new javax.swing.GroupLayout(panelIconWallet5);
        panelIconWallet5.setLayout(panelIconWallet5Layout);
        panelIconWallet5Layout.setHorizontalGroup(
            panelIconWallet5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelIconWallet5Layout.setVerticalGroup(
            panelIconWallet5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelIconLaundry2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconLaundry2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconLaundry2Layout = new javax.swing.GroupLayout(panelIconLaundry2);
        panelIconLaundry2.setLayout(panelIconLaundry2Layout);
        panelIconLaundry2Layout.setHorizontalGroup(
            panelIconLaundry2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconLaundry2Layout.setVerticalGroup(
            panelIconLaundry2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        panelIconUser4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconUser4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconUser4Layout = new javax.swing.GroupLayout(panelIconUser4);
        panelIconUser4.setLayout(panelIconUser4Layout);
        panelIconUser4Layout.setHorizontalGroup(
            panelIconUser4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconUser4Layout.setVerticalGroup(
            panelIconUser4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelIconBox4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconBox4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconBox4Layout = new javax.swing.GroupLayout(panelIconBox4);
        panelIconBox4.setLayout(panelIconBox4Layout);
        panelIconBox4Layout.setHorizontalGroup(
            panelIconBox4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconBox4Layout.setVerticalGroup(
            panelIconBox4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("LaundryKu");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Laundry Management System");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Dashboard");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Inventory");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Customer");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Settings");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Log Out");

        panelIconGear4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconGear4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconGear4Layout = new javax.swing.GroupLayout(panelIconGear4);
        panelIconGear4.setLayout(panelIconGear4Layout);
        panelIconGear4Layout.setHorizontalGroup(
            panelIconGear4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconGear4Layout.setVerticalGroup(
            panelIconGear4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelIconLogout4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconLogout4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconLogout4Layout = new javax.swing.GroupLayout(panelIconLogout4);
        panelIconLogout4.setLayout(panelIconLogout4Layout);
        panelIconLogout4Layout.setHorizontalGroup(
            panelIconLogout4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconLogout4Layout.setVerticalGroup(
            panelIconLogout4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        panelIconRumah1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconRumah1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconRumah1Layout = new javax.swing.GroupLayout(panelIconRumah1);
        panelIconRumah1.setLayout(panelIconRumah1Layout);
        panelIconRumah1Layout.setHorizontalGroup(
            panelIconRumah1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconRumah1Layout.setVerticalGroup(
            panelIconRumah1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Transaksi");

        javax.swing.GroupLayout panelSidebarLayout = new javax.swing.GroupLayout(panelSidebar);
        panelSidebar.setLayout(panelSidebarLayout);
        panelSidebarLayout.setHorizontalGroup(
            panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSidebarLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelIconBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelIconUser4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelIconWallet5, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
                    .addComponent(panelIconGear4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelIconLogout4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelIconLaundry2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelIconRumah1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(jLabel1)
                    .addComponent(jLabel9)
                    .addComponent(jLabel5)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(46, 46, 46))
        );
        panelSidebarLayout.setVerticalGroup(
            panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSidebarLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelSidebarLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6))
                    .addComponent(panelIconLaundry2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelIconRumah1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelSidebarLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel7)))
                .addGap(40, 40, 40)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelIconWallet5, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE))
                .addGap(40, 40, 40)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelIconBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelIconUser4, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE))
                .addGap(40, 40, 40)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelIconGear4, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE))
                .addGap(40, 40, 40)
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelIconLogout4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        getContentPane().add(panelSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 370, 720));

        panelKonten.setBackground(new java.awt.Color(255, 255, 255));
        panelKonten.setLayout(new java.awt.BorderLayout());

        backgroundPanel.setBackground(new java.awt.Color(15, 83, 124));

        lblSelamatDatang.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblSelamatDatang.setForeground(new java.awt.Color(255, 255, 255));
        lblSelamatDatang.setText("Selamat Datang :");

        panelTabel.setBackground(new java.awt.Color(30, 58, 82));

        tableCustom1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nota ID", "Customer", "Status Pembayarn", "Status Laundry"
            }
        ));
        tableCustom1.setRequestFocusEnabled(false);
        tableCustom1.setShowGrid(true);
        tableCustom1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableCustom1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tableCustom1);

        panelIconPanahKanan1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconPanahKanan1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconPanahKanan1Layout = new javax.swing.GroupLayout(panelIconPanahKanan1);
        panelIconPanahKanan1.setLayout(panelIconPanahKanan1Layout);
        panelIconPanahKanan1Layout.setHorizontalGroup(
            panelIconPanahKanan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconPanahKanan1Layout.setVerticalGroup(
            panelIconPanahKanan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelIconPanahKiri1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconPanahKiri1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconPanahKiri1Layout = new javax.swing.GroupLayout(panelIconPanahKiri1);
        panelIconPanahKiri1.setLayout(panelIconPanahKiri1Layout);
        panelIconPanahKiri1Layout.setHorizontalGroup(
            panelIconPanahKiri1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconPanahKiri1Layout.setVerticalGroup(
            panelIconPanahKiri1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        panelIconCreate1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelIconCreate1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelIconCreate1Layout = new javax.swing.GroupLayout(panelIconCreate1);
        panelIconCreate1.setLayout(panelIconCreate1Layout);
        panelIconCreate1Layout.setHorizontalGroup(
            panelIconCreate1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        panelIconCreate1Layout.setVerticalGroup(
            panelIconCreate1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 56, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelTabelLayout = new javax.swing.GroupLayout(panelTabel);
        panelTabel.setLayout(panelTabelLayout);
        panelTabelLayout.setHorizontalGroup(
            panelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTabelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 830, Short.MAX_VALUE)
                    .addGroup(panelTabelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(panelIconPanahKiri1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(panelIconPanahKanan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(panelIconCreate1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)))
                .addGap(20, 20, 20))
        );
        panelTabelLayout.setVerticalGroup(
            panelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTabelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(panelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panelIconCreate1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(panelIconPanahKanan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelIconPanahKiri1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(13, 13, 13))
        );

        lblPendapatan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblPendapatan.setText("Omzet");

        javax.swing.GroupLayout cardPendapatan1Layout = new javax.swing.GroupLayout(cardPendapatan1);
        cardPendapatan1.setLayout(cardPendapatan1Layout);
        cardPendapatan1Layout.setHorizontalGroup(
            cardPendapatan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardPendapatan1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPendapatan, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );
        cardPendapatan1Layout.setVerticalGroup(
            cardPendapatan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardPendapatan1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblPendapatan, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblPesanan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblPesanan.setText("Pesanan Dalam Proses");

        javax.swing.GroupLayout cardPesanan1Layout = new javax.swing.GroupLayout(cardPesanan1);
        cardPesanan1.setLayout(cardPesanan1Layout);
        cardPesanan1Layout.setHorizontalGroup(
            cardPesanan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardPesanan1Layout.createSequentialGroup()
                .addComponent(lblPesanan)
                .addGap(0, 12, Short.MAX_VALUE))
        );
        cardPesanan1Layout.setVerticalGroup(
            cardPesanan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardPesanan1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblPesanan)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        lblTotalStok.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotalStok.setText("Total Stok Bahan Baku");

        javax.swing.GroupLayout cardStokBahan4Layout = new javax.swing.GroupLayout(cardStokBahan4);
        cardStokBahan4.setLayout(cardStokBahan4Layout);
        cardStokBahan4Layout.setHorizontalGroup(
            cardStokBahan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cardStokBahan4Layout.createSequentialGroup()
                .addContainerGap(87, Short.MAX_VALUE)
                .addComponent(lblTotalStok, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(100, 100, 100))
        );
        cardStokBahan4Layout.setVerticalGroup(
            cardStokBahan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardStokBahan4Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(lblTotalStok)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout backgroundPanelLayout = new javax.swing.GroupLayout(backgroundPanel);
        backgroundPanel.setLayout(backgroundPanelLayout);
        backgroundPanelLayout.setHorizontalGroup(
            backgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundPanelLayout.createSequentialGroup()
                .addGap(387, 387, 387)
                .addGroup(backgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelTabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(backgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(lblSelamatDatang, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(backgroundPanelLayout.createSequentialGroup()
                            .addComponent(cardPendapatan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(50, 50, 50)
                            .addComponent(cardPesanan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(50, 50, 50)
                            .addComponent(cardStokBahan4, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        backgroundPanelLayout.setVerticalGroup(
            backgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundPanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(lblSelamatDatang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(backgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(cardPesanan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cardStokBahan4, javax.swing.GroupLayout.DEFAULT_SIZE, 97, Short.MAX_VALUE)
                    .addComponent(cardPendapatan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(44, 44, 44)
                .addComponent(panelTabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(78, 78, 78))
        );

        panelKonten.add(backgroundPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelKonten, new org.netbeans.lib.awtextra.AbsoluteConstraints(-4, 0, 1290, 720));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void panelIconUser4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconUser4MouseClicked
        // TODO add your handling code here:
        showPanel("pelanggan");
    }//GEN-LAST:event_panelIconUser4MouseClicked

    private void panelIconWallet5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconWallet5MouseClicked
        // TODO add your handling code here:
        showPanel("transaksi");
    }//GEN-LAST:event_panelIconWallet5MouseClicked

    private void panelIconBox4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconBox4MouseClicked
        // TODO add your handling code here:
        showPanel("inventaris");
    }//GEN-LAST:event_panelIconBox4MouseClicked

    private void panelIconGear4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconGear4MouseClicked
        // TODO add your handling code here:
        if (panelIconGear4.isVisible()) {
         showPanel("setting");
        }
    }//GEN-LAST:event_panelIconGear4MouseClicked

    private void panelIconLogout4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconLogout4MouseClicked
        // TODO add your handling code here:
        this.dispose(); // Menutup MainDashboard secara permanen dan membebaskan memori RAM
    
    // Membuka kembali LoginForm baru di tengah layar
    LoginForm loginForm = new LoginForm();
    loginForm.setLocationRelativeTo(null);
    loginForm.setVisible(true);
        
    }//GEN-LAST:event_panelIconLogout4MouseClicked

    private void panelIconPanahKiri1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconPanahKiri1MouseClicked
        // TODO add your handling code here:
        if (currentPage > 0) {
            currentPage--;
            loadTableData();
        }
    }//GEN-LAST:event_panelIconPanahKiri1MouseClicked

    private void panelIconPanahKanan1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconPanahKanan1MouseClicked
        // TODO add your handling code here:
        currentPage++;
        loadTableData();
    }//GEN-LAST:event_panelIconPanahKanan1MouseClicked

    private void panelIconLaundry2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconLaundry2MouseClicked
        // TODO add your handling code here:
        
    }//GEN-LAST:event_panelIconLaundry2MouseClicked

    private void panelIconRumah1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconRumah1MouseClicked
        // TODO add your handling code here:
        showPanel("dashboard");
    }//GEN-LAST:event_panelIconRumah1MouseClicked

    private void tableCustom1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableCustom1MouseClicked
        // TODO add your handling code here:
    int baris = tableCustom1.getSelectedRow();
    if (baris != -1) {
        // KUNCI AMAN: Ambil objeknya terlebih dahulu, jangan langsung dipaksa .toString()
        Object cellValue = tableCustom1.getValueAt(baris, 0);
        
        if (cellValue != null) {
            noNotaDashboardTerpilih = cellValue.toString();
            System.out.println("[Sesi Dashboard] Nota Terkunci: " + noNotaDashboardTerpilih);
        } else {
            // Jika baris yang diklik ternyata kosong, kosongkan variabel seleksi
            noNotaDashboardTerpilih = "";
            }
        }
    }//GEN-LAST:event_tableCustom1MouseClicked

    private void panelIconCreate1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelIconCreate1MouseClicked
        // TODO add your handling code here:
        if (noNotaDashboardTerpilih.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Silakan klik dan pilih salah satu nomor nota pada tabel terlebih dahulu!", 
            "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 2. Sediakan opsi pilihan status cucian dalam bentuk combo-box dialog yang bersih
    String[] opsiStatus = {"Antrean", "Proses", "Selesai", "Diambil"};
    String statusDipilih = (String) javax.swing.JOptionPane.showInputDialog(
        this,
        "Pilih Status Baru untuk Nota: " + noNotaDashboardTerpilih,
        "Ubah Status Pesanan",
        javax.swing.JOptionPane.QUESTION_MESSAGE,
        null,
        opsiStatus,
        opsiStatus[0]
    );

    // 3. Jika user menekan tombol 'Cancel' atau menyilang dialog, batalkan proses
    if (statusDipilih != null) {
        // Tembak langsung ke controller
        String hasil = transaksiController.prosesUpdateStatusCucian(noNotaDashboardTerpilih, statusDipilih);
        
        if (hasil.equalsIgnoreCase("SUKSES")) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Status pesanan berhasil diperbarui menjadi: " + statusDipilih, 
                "Sukses", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            
            // 4. Reset state & panggil fungsi refresh tabel bawaan dashboard Anda
            noNotaDashboardTerpilih = ""; 
            loadTableData(); // Mengosongkan sisa data lama dan memuat ulang data baru dari MySQL
            
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, hasil, "Gagal", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_panelIconCreate1MouseClicked

   private void loadTableData() {
    // Perbaikan: Gunakan tipe data model yang benar
    java.util.ArrayList<model.TransaksiLaundry> data = transaksiController.dapatkanTabelGlobalTransaksi(LIMIT, currentPage * LIMIT);
    
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tableCustom1.getModel();
    model.setRowCount(0); 
    
    // Isi tabel menggunakan Objek, bukan array indeks
    for (model.TransaksiLaundry trans : data) {
        model.addRow(new Object[]{
            trans.getNoNota(),
            trans.getPelanggan().getNama(), // Mengakses relasi pelanggan
            trans.getStatusPembayaran(),
            trans.getStatusCucian()
        });
    }
}
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private view.PanelKananPremium backgroundPanel;
    private view.CardPendapatan cardPendapatan1;
    private view.CardPesanan cardPesanan1;
    private view.CardStokBahan cardStokBahan4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblPendapatan;
    private javax.swing.JLabel lblPesanan;
    private javax.swing.JLabel lblSelamatDatang;
    private javax.swing.JLabel lblTotalStok;
    private view.PanelIconBox panelIconBox4;
    private view.PanelIconCreate panelIconCreate1;
    private view.PanelIconGear panelIconGear4;
    private view.PanelIconLaundry panelIconLaundry2;
    private view.PanelIconLogout panelIconLogout4;
    private view.PanelIconPanahKanan panelIconPanahKanan1;
    private view.PanelIconPanahKiri panelIconPanahKiri1;
    private view.PanelIconRumah panelIconRumah1;
    private view.PanelIconUser panelIconUser4;
    private view.PanelIconWallet panelIconWallet5;
    private javax.swing.JPanel panelKonten;
    private view.PanelKiriPremium panelSidebar;
    private javax.swing.JPanel panelTabel;
    private view.TableCustom tableCustom1;
    // End of variables declaration//GEN-END:variables
}