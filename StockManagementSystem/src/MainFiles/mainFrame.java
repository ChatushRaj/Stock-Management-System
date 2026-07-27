/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MainFiles;

/**
 *
 * @author Chatush Raj
 */
public class mainFrame extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form mainFrame
     */
    public mainFrame() {
        initComponents();
        setTitle("Chatush Raj | Inventory Management System");

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(mainFrame.this);
            }
        });
    }

    /**
     * Builds the dashboard's layout by hand (header bar + sidebar
     * navigation + content area) instead of NetBeans GroupLayout. All
     * original component fields and event handlers are preserved so every
     * button click still does exactly what it did before. Because this is
     * now hand-written, this screen is no longer paired with a NetBeans
     * .form file for drag-and-drop editing.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(980, 620));

        // --- Menu bar (mirrors the sidebar navigation) ---
        javax.swing.JMenuBar menuBar = new javax.swing.JMenuBar();

        javax.swing.JMenu modulesMenu = new javax.swing.JMenu("Modules");
        addMenuItem(modulesMenu, "Add Product", e -> jButton1ActionPerformed(null));
        addMenuItem(modulesMenu, "Search Product", e -> jButton2MouseClicked(null));
        addMenuItem(modulesMenu, "Inventory", e -> jButton4MouseClicked(null));
        addMenuItem(modulesMenu, "Purchase", e -> jButton3ActionPerformed(null));
        addMenuItem(modulesMenu, "Return Product", e -> jButton6ActionPerformed(null));
        addMenuItem(modulesMenu, "Track Sales", e -> jButton7ActionPerformed(null));

        javax.swing.JMenu fileMenu = new javax.swing.JMenu("File");
        addMenuItem(fileMenu, "Logout", e -> jButton5MouseClicked(null));
        fileMenu.addSeparator();
        addMenuItem(fileMenu, "Exit", e -> System.exit(0));

        javax.swing.JMenu helpMenu = new javax.swing.JMenu("Help");
        addMenuItem(helpMenu, "About", e -> javax.swing.JOptionPane.showMessageDialog(this,
                "Chatush Raj Inventory Management System\nDesktop inventory, sales, and purchasing.",
                "About", javax.swing.JOptionPane.INFORMATION_MESSAGE));

        menuBar.add(modulesMenu);
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        // --- Header bar ---
        AppTheme.AccentPanel headerBar = new AppTheme.AccentPanel(AppTheme.PRIMARY_DARK);
        headerBar.setLayout(new java.awt.BorderLayout());
        headerBar.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 24, 14, 24));

        javax.swing.JPanel headerText = new javax.swing.JPanel();
        headerText.setOpaque(false);
        headerText.setLayout(new java.awt.GridLayout(2, 1));
        javax.swing.JLabel appName = new javax.swing.JLabel("Chatush Raj Inventory Management System");
        appName.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        appName.setForeground(java.awt.Color.WHITE);
        javax.swing.JLabel appTagline = new javax.swing.JLabel("Retailer Dashboard");
        appTagline.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        appTagline.setForeground(new java.awt.Color(0xCBD5E1));
        headerText.add(appName);
        headerText.add(appTagline);
        headerBar.add(headerText, java.awt.BorderLayout.WEST);

        // --- Sidebar navigation ---
        AppTheme.AccentPanel sidebar = new AppTheme.AccentPanel(new java.awt.Color(0x1E293B));
        sidebar.setPreferredSize(new java.awt.Dimension(230, 10));
        sidebar.setLayout(new javax.swing.BoxLayout(sidebar, javax.swing.BoxLayout.Y_AXIS));
        sidebar.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 0, 18, 0));

        jButton1.setText("Add Product");
        jButton1.setIcon(AppIcons.addPlus(18, java.awt.Color.WHITE));
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Search Product");
        jButton2.setIcon(AppIcons.search(18, java.awt.Color.WHITE));
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton2MouseClicked(evt);
            }
        });
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton4.setText("Inventory");
        jButton4.setIcon(AppIcons.inventoryBox(18, java.awt.Color.WHITE));
        jButton4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton4MouseClicked(evt);
            }
        });

        jButton3.setText("Purchase");
        jButton3.setIcon(AppIcons.purchase(18, java.awt.Color.WHITE));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton6.setText("Return Product");
        jButton6.setIcon(AppIcons.returnArrow(18, java.awt.Color.WHITE));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setText("Track Sales");
        jButton7.setIcon(AppIcons.trackChart(18, java.awt.Color.WHITE));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton5.setText("Logout");
        jButton5.setIcon(AppIcons.logout(18, java.awt.Color.WHITE));
        jButton5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton5MouseClicked(evt);
            }
        });
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.JButton[] navButtons = {jButton1, jButton2, jButton4, jButton3, jButton6, jButton7};
        for (javax.swing.JButton b : navButtons) {
            AppTheme.styleSidebarButton(b);
            sidebar.add(b);
        }
        sidebar.add(javax.swing.Box.createVerticalGlue());
        sidebar.add(new javax.swing.JSeparator() {
            private static final long serialVersionUID = 1L;
            { setForeground(new java.awt.Color(0x334155)); setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 1)); setAlignmentX(java.awt.Component.LEFT_ALIGNMENT); }
        });
        AppTheme.styleSidebarButton(jButton5);
        sidebar.add(jButton5);

        // --- Content area ---
        jPanel1 = new javax.swing.JPanel(); // repurposed as the main content panel
        jPanel1.setLayout(new java.awt.GridBagLayout());
        AppTheme.styleSurface(jPanel1);

        AppTheme.RoundedPanel welcomeCard = new AppTheme.RoundedPanel();
        welcomeCard.setLayout(new java.awt.BorderLayout());
        welcomeCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(36, 40, 36, 40));
        welcomeCard.setPreferredSize(new java.awt.Dimension(560, 170));

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        jLabel1.setForeground(AppTheme.TEXT_PRIMARY);
        jLabel1.setText("Welcome to the Inventory Dashboard");

        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jLabel2.setForeground(AppTheme.TEXT_MUTED);
        jLabel2.setText("<html>Use the navigation on the left (or the Modules menu above) to manage products, "
                + "process sales, handle purchases and returns, and track daily sales totals.</html>");

        javax.swing.JPanel welcomeText = new javax.swing.JPanel();
        welcomeText.setOpaque(false);
        welcomeText.setLayout(new javax.swing.BoxLayout(welcomeText, javax.swing.BoxLayout.Y_AXIS));
        welcomeText.add(jLabel1);
        welcomeText.add(javax.swing.Box.createVerticalStrut(10));
        welcomeText.add(jLabel2);
        welcomeCard.add(welcomeText, java.awt.BorderLayout.CENTER);

        jPanel1.add(welcomeCard, new java.awt.GridBagConstraints());

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(headerBar, java.awt.BorderLayout.NORTH);
        getContentPane().add(sidebar, java.awt.BorderLayout.WEST);
        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void addMenuItem(javax.swing.JMenu menu, String text, java.awt.event.ActionListener action) {
        javax.swing.JMenuItem item = new javax.swing.JMenuItem(text);
        item.addActionListener(action);
        menu.add(item);
    }

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        
        this.setVisible(false);
        addproduct ab = new addproduct();
        ab.setVisible(true);
        
    }//GEN-LAST:event_jButton1MouseClicked

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked
         this.setVisible(false);
         Searchproduct ab = new Searchproduct();
        ab.setVisible(true);
    }//GEN-LAST:event_jButton2MouseClicked

    private void jButton5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseClicked
        int choice = javax.swing.JOptionPane.showConfirmDialog(this,
                "Are you sure you want to log out?", "Confirm Logout",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE);
        if (choice == javax.swing.JOptionPane.YES_OPTION) {
            this.setVisible(false);
            Login ab = new Login(this, true);
            ab.setVisible(true);
        }
    }//GEN-LAST:event_jButton5MouseClicked

    private void jButton4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton4MouseClicked
       this.setVisible(false);
         Inventory ab = new Inventory();
        ab.setVisible(true);
    }//GEN-LAST:event_jButton4MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
     this.setVisible(false);
         returnproduct ab1 = new returnproduct();
        ab1.setVisible(true);    // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
    this.setVisible(false);
         Purchase ab1 = new Purchase();
        ab1.setVisible(true);    // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
     this.setVisible(false);
         Track ab1 = new Track();
        ab1.setVisible(true);   // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // Applies the shared application theme (see AppTheme.java) instead of
        // duplicating this Nimbus look-and-feel boilerplate in every screen.
        AppTheme.apply();

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new mainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
