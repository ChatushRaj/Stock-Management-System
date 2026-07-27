/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MainFiles;

import javax.swing.JOptionPane;

/**
 *
 * @author Chatush Raj
 */
public class Login extends javax.swing.JDialog {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form Login
     */
    public Login(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setTitle("Chatush Raj | Inventory Management System - Retailer Login");
        getRootPane().setDefaultButton(login);

        // Modern, consistent login screen styling (see AppTheme.java).
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(login);
        AppTheme.styleSecondaryButton(jButton1);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(Login.this);
            }
        });
    }

    Login() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * Builds the login screen's layout by hand (branded split panel +
     * card-based form) instead of using NetBeans GroupLayout. All the
     * same component fields and event handlers from the original
     * generated code are preserved, so every click/keystroke still does
     * exactly what it did before - only the visual arrangement changed.
     * Because this is now hand-written, this screen is no longer
     * paired with a NetBeans .form file for drag-and-drop editing.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        uname = new javax.swing.JTextField();
        pass = new javax.swing.JPasswordField();
        login = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        java.awt.Font labelFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13);
        java.awt.Font fieldFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15);

        // --- Left brand panel ---
        AppTheme.AccentPanel brandPanel = new AppTheme.AccentPanel(AppTheme.PRIMARY_DARK);
        brandPanel.setPreferredSize(new java.awt.Dimension(300, 460));
        brandPanel.setLayout(new java.awt.GridBagLayout());

        javax.swing.JPanel brandInner = new javax.swing.JPanel();
        brandInner.setOpaque(false);
        brandInner.setLayout(new javax.swing.BoxLayout(brandInner, javax.swing.BoxLayout.Y_AXIS));

        javax.swing.JLabel brandMark = new javax.swing.JLabel(AppIcons.inventoryBox(56, java.awt.Color.WHITE));
        brandMark.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        javax.swing.JLabel brandTitle = new javax.swing.JLabel("Chatush Raj");
        brandTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        brandTitle.setForeground(java.awt.Color.WHITE);
        brandTitle.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        javax.swing.JLabel brandSubtitle = new javax.swing.JLabel("Inventory Management System");
        brandSubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        brandSubtitle.setForeground(new java.awt.Color(0xCBD5E1));
        brandSubtitle.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        brandInner.add(brandMark);
        brandInner.add(javax.swing.Box.createVerticalStrut(14));
        brandInner.add(brandTitle);
        brandInner.add(javax.swing.Box.createVerticalStrut(4));
        brandInner.add(brandSubtitle);
        brandPanel.add(brandInner);

        // --- Right form card ---
        AppTheme.RoundedPanel formCard = new AppTheme.RoundedPanel(0);
        formCard.setBackground(java.awt.Color.WHITE);
        formCard.setLayout(new java.awt.GridBagLayout());
        formCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(40, 44, 40, 44));

        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.insets = new java.awt.Insets(0, 0, 6, 0);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        jLabel1.setText("Retailer Login");
        jLabel1.setForeground(AppTheme.TEXT_PRIMARY);
        c.gridy = 0;
        c.insets = new java.awt.Insets(0, 0, 4, 0);
        formCard.add(jLabel1, c);

        javax.swing.JLabel welcomeSub = new javax.swing.JLabel("Sign in to manage inventory, sales, and purchases.");
        welcomeSub.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        welcomeSub.setForeground(AppTheme.TEXT_MUTED);
        c.gridy = 1;
        c.insets = new java.awt.Insets(0, 0, 22, 0);
        formCard.add(welcomeSub, c);

        jLabel2.setFont(labelFont);
        jLabel2.setText("Username");
        jLabel2.setForeground(AppTheme.TEXT_PRIMARY);
        c.gridy = 2;
        c.insets = new java.awt.Insets(0, 0, 6, 0);
        formCard.add(jLabel2, c);

        uname.setFont(fieldFont);
        uname.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(AppTheme.BORDER, 1, true),
                javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        c.gridy = 3;
        c.insets = new java.awt.Insets(0, 0, 18, 0);
        formCard.add(uname, c);

        jLabel3.setFont(labelFont);
        jLabel3.setText("Password");
        jLabel3.setForeground(AppTheme.TEXT_PRIMARY);
        c.gridy = 4;
        c.insets = new java.awt.Insets(0, 0, 6, 0);
        formCard.add(jLabel3, c);

        pass.setFont(fieldFont);
        pass.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(AppTheme.BORDER, 1, true),
                javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        c.gridy = 5;
        c.insets = new java.awt.Insets(0, 0, 26, 0);
        formCard.add(pass, c);

        login.setText("LOGIN");
        login.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                loginMouseClicked(evt);
            }
        });
        login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginActionPerformed(evt);
            }
        });
        c.gridy = 6;
        c.insets = new java.awt.Insets(0, 0, 16, 0);
        formCard.add(login, c);

        javax.swing.JSeparator sep = new javax.swing.JSeparator();
        c.gridy = 7;
        c.insets = new java.awt.Insets(0, 0, 16, 0);
        formCard.add(sep, c);

        jButton1.setText("Supplier Login");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        c.gridy = 8;
        c.insets = new java.awt.Insets(0, 0, 0, 0);
        formCard.add(jButton1, c);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(brandPanel, java.awt.BorderLayout.WEST);
        getContentPane().add(formCard, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void loginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loginMouseClicked
        performLogin();
    }//GEN-LAST:event_loginMouseClicked

    private void loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginActionPerformed
        performLogin();
    }//GEN-LAST:event_loginActionPerformed

    /**
     * Validates the entered credentials and either opens the main
     * application window or shows an appropriate error message.
     * Shared by both the mouse click handler and the Enter-key
     * (default button) action so both trigger the same behavior.
     */
    private void performLogin() {
        String enteredUser = uname.getText().trim();
        String enteredPass = new String(pass.getPassword()).trim();

        if (enteredUser.isEmpty() || enteredPass.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both username and password.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
        } else if (enteredUser.equals("admin") && enteredPass.equals("123")) {
            this.setVisible(false);
            mainFrame d = new mainFrame();
            d.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password. Please try again.",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            uname.setText(null);
            pass.setText(null);
            uname.requestFocusInWindow();
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
 this.setVisible(false);
         Slogin ab1 = new Slogin();
        ab1.setVisible(true);       // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // Applies the shared application theme (see AppTheme.java) instead of
        // duplicating this Nimbus look-and-feel boilerplate in every screen.
        AppTheme.apply();

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Login dialog = new Login(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton login;
    private javax.swing.JPasswordField pass;
    private javax.swing.JTextField uname;
    // End of variables declaration
}
