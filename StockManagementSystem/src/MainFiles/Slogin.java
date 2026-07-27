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
public class Slogin extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form Slogin
     */
    public Slogin() {
        initComponents();
        setTitle("Chatush Raj | Inventory Management System - Supplier Login");
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleSecondaryButton(jButton5);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(Slogin.this);
            }
        });
    }

    /**
     * Builds this screen's layout by hand (branded split panel + card
     * form) instead of NetBeans GroupLayout, matching Login.java's style.
     * All original component fields and event handlers are preserved.
     * Because this is now hand-written, this screen is no longer paired
     * with a NetBeans .form file.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JPasswordField();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        java.awt.Font labelFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13);
        java.awt.Font fieldFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15);

        // --- Left brand panel ---
        AppTheme.AccentPanel brandPanel = new AppTheme.AccentPanel(AppTheme.PRIMARY_DARK);
        brandPanel.setPreferredSize(new java.awt.Dimension(300, 440));
        brandPanel.setLayout(new java.awt.GridBagLayout());

        javax.swing.JPanel brandInner = new javax.swing.JPanel();
        brandInner.setOpaque(false);
        brandInner.setLayout(new javax.swing.BoxLayout(brandInner, javax.swing.BoxLayout.Y_AXIS));

        javax.swing.JLabel brandMark = new javax.swing.JLabel(AppIcons.purchase(56, java.awt.Color.WHITE));
        brandMark.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        javax.swing.JLabel brandTitle = new javax.swing.JLabel("Chatush Raj");
        brandTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        brandTitle.setForeground(java.awt.Color.WHITE);
        brandTitle.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        javax.swing.JLabel brandSubtitle = new javax.swing.JLabel("Supplier Portal");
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

        jLabel3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        jLabel3.setText("Supplier Login");
        jLabel3.setForeground(AppTheme.TEXT_PRIMARY);
        c.gridy = 0;
        c.insets = new java.awt.Insets(0, 0, 22, 0);
        formCard.add(jLabel3, c);

        jLabel1.setFont(labelFont);
        jLabel1.setText("Username");
        jLabel1.setForeground(AppTheme.TEXT_PRIMARY);
        c.gridy = 1;
        c.insets = new java.awt.Insets(0, 0, 6, 0);
        formCard.add(jLabel1, c);

        jTextField1.setFont(fieldFont);
        jTextField1.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(AppTheme.BORDER, 1, true),
                javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        c.gridy = 2;
        c.insets = new java.awt.Insets(0, 0, 18, 0);
        formCard.add(jTextField1, c);

        jLabel2.setFont(labelFont);
        jLabel2.setText("Password");
        jLabel2.setForeground(AppTheme.TEXT_PRIMARY);
        c.gridy = 3;
        c.insets = new java.awt.Insets(0, 0, 6, 0);
        formCard.add(jLabel2, c);

        jTextField2.setFont(fieldFont);
        jTextField2.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(AppTheme.BORDER, 1, true),
                javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        c.gridy = 4;
        c.insets = new java.awt.Insets(0, 0, 26, 0);
        formCard.add(jTextField2, c);

        jButton1.setText("LOGIN");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        c.gridy = 5;
        c.insets = new java.awt.Insets(0, 0, 16, 0);
        formCard.add(jButton1, c);

        javax.swing.JSeparator sep = new javax.swing.JSeparator();
        c.gridy = 6;
        c.insets = new java.awt.Insets(0, 0, 16, 0);
        formCard.add(sep, c);

        jButton5.setText("Back to Retailer Login");
        jButton5.setIcon(AppIcons.back(16, AppTheme.TEXT_PRIMARY));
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
        c.gridy = 7;
        c.insets = new java.awt.Insets(0, 0, 0, 0);
        formCard.add(jButton5, c);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(brandPanel, java.awt.BorderLayout.WEST);
        getContentPane().add(formCard, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String enteredUser = jTextField1.getText().trim();
        String enteredPass = new String(jTextField2.getPassword()).trim();

        if (enteredUser.isEmpty() || enteredPass.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both username and password.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
        } else if (enteredUser.equals("supplier") && enteredPass.equals("123")) {
            this.setVisible(false);
            supplierapprove ab1 = new supplierapprove();
            ab1.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password. Please try again.",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            jTextField1.setText(null);
            jTextField2.setText(null);
            jTextField1.requestFocusInWindow();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseClicked
        this.setVisible(false);
        Login ab = new Login(this, true);
        ab.setVisible(true);
    }//GEN-LAST:event_jButton5MouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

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
                new Slogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JPasswordField jTextField2;
    // End of variables declaration//GEN-END:variables
}
