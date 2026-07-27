/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MainFiles;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

/**
 *
 * @author Chatush Raj
 */
public class addproduct extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form addBook
     */
    public addproduct() {
        initComponents();
        setTitle("Chatush Raj | Inventory Management System - Add Product");
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleSecondaryButton(jButton2);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(addproduct.this);
            }
        });
    }

    /**
     * Builds this screen's layout by hand (toolbar + card-based product
     * form) instead of NetBeans GroupLayout. All original component
     * fields and event handlers are preserved. Because this is now
     * hand-written, this screen is no longer paired with a NetBeans
     * .form file.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        TextBox1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        TextBox2 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        TextBox4 = new javax.swing.JTextField();
        TextBox3 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        TextBox5 = new javax.swing.JTextField();
        TextBox6 = new javax.swing.JTextField();
        TextBox7 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(760, 640));

        // --- Toolbar ---
        javax.swing.JPanel toolbar = new javax.swing.JPanel(new java.awt.BorderLayout());
        toolbar.setOpaque(false);
        toolbar.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 24, 10, 24));

        jButton2.setText("Back");
        jButton2.setIcon(AppIcons.back(16, AppTheme.TEXT_PRIMARY));
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton2MouseClicked(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        jLabel3.setText("Add Product");
        jLabel3.setForeground(AppTheme.PRIMARY_DARK);
        jLabel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 0, 0));

        javax.swing.JPanel toolbarLeft = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        toolbarLeft.setOpaque(false);
        toolbarLeft.add(jButton2);
        toolbarLeft.add(jLabel3);
        toolbar.add(toolbarLeft, java.awt.BorderLayout.WEST);

        // --- Product form card ---
        AppTheme.RoundedPanel formCard = new AppTheme.RoundedPanel();
        formCard.setLayout(new java.awt.GridBagLayout());
        formCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(28, 32, 28, 32));

        jLabel4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel4.setText("Item ID");
        jLabel4.setForeground(AppTheme.TEXT_MUTED);
        TextBox1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel5.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel5.setText("Item Name");
        jLabel5.setForeground(AppTheme.TEXT_MUTED);
        TextBox2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel6.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel6.setText("Quantity");
        jLabel6.setForeground(AppTheme.TEXT_MUTED);
        TextBox3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel7.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel7.setText("Price Per Unit");
        jLabel7.setForeground(AppTheme.TEXT_MUTED);
        TextBox4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel9.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel9.setText("MFD");
        jLabel9.setForeground(AppTheme.TEXT_MUTED);
        TextBox5.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel8.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel8.setText("EXP");
        jLabel8.setForeground(AppTheme.TEXT_MUTED);
        TextBox6.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel10.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel10.setText("Batch No.");
        jLabel10.setForeground(AppTheme.TEXT_MUTED);
        TextBox7.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        for (javax.swing.JTextField tf : new javax.swing.JTextField[]{TextBox1, TextBox2, TextBox3, TextBox4, TextBox5, TextBox6, TextBox7}) {
            tf.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(AppTheme.BORDER, 1, true),
                    javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        }

        jButton1.setText("Add Product");
        jButton1.setIcon(AppIcons.addPlus(16, java.awt.Color.WHITE));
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

        java.awt.GridBagConstraints fc = new java.awt.GridBagConstraints();
        fc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        fc.weightx = 1;
        fc.insets = new java.awt.Insets(0, 0, 4, 20);

        Object[][] rows = {
            {jLabel4, TextBox1, jLabel5, TextBox2},
            {jLabel6, TextBox3, jLabel7, TextBox4},
            {jLabel9, TextBox5, jLabel8, TextBox6},
            {jLabel10, TextBox7, null, null}
        };

        int gy = 0;
        for (Object[] row : rows) {
            fc.gridy = gy;
            fc.insets = new java.awt.Insets(0, 0, 4, 20);
            fc.gridx = 0; formCard.add((javax.swing.JLabel) row[0], fc);
            if (row[2] != null) { fc.gridx = 1; formCard.add((javax.swing.JLabel) row[2], fc); }
            gy++;

            fc.gridy = gy;
            fc.insets = new java.awt.Insets(0, 0, 16, 20);
            fc.gridx = 0; formCard.add((javax.swing.JTextField) row[1], fc);
            if (row[3] != null) { fc.gridx = 1; formCard.add((javax.swing.JTextField) row[3], fc); }
            gy++;
        }

        java.awt.GridBagConstraints btnConstraints = new java.awt.GridBagConstraints();
        btnConstraints.gridx = 1;
        btnConstraints.gridy = gy;
        btnConstraints.anchor = java.awt.GridBagConstraints.EAST;
        btnConstraints.insets = new java.awt.Insets(8, 0, 0, 0);
        formCard.add(jButton1, btnConstraints);

        javax.swing.JPanel centerWrap = new javax.swing.JPanel(new java.awt.GridBagLayout());
        centerWrap.setOpaque(false);
        centerWrap.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 24, 20, 24));
        centerWrap.add(formCard, new java.awt.GridBagConstraints());

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(toolbar, java.awt.BorderLayout.NORTH);
        getContentPane().add(centerWrap, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }


    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        String itemId = TextBox1.getText().trim();
        String itemName = TextBox2.getText().trim();
        String quantityText = TextBox3.getText().trim();
        String priceText = TextBox4.getText().trim();
        String mfd = TextBox5.getText().trim();
        String exp = TextBox6.getText().trim();
        String batchNo = TextBox7.getText().trim();

        // --- Validation ---
        if (itemId.isEmpty() || itemName.isEmpty() || quantityText.isEmpty()
                || priceText.isEmpty() || mfd.isEmpty() || exp.isEmpty() || batchNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields before saving.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int quantity;
        double price;
        try {
            quantity = Integer.parseInt(quantityText);
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Quantity must be a whole number and Price must be a valid number.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (quantity < 0) {
            JOptionPane.showMessageDialog(this, "Quantity cannot be negative.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (price < 0) {
            JOptionPane.showMessageDialog(this, "Price cannot be negative.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String insertSql = "INSERT INTO inventory (item_id, item_name, quantity, price, mfd, exp, batchno) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = DBConnect.ConnectDb();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Could not connect to the database. Please try again later.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (PreparedStatement smt3 = con.prepareStatement(insertSql)) {

            smt3.setString(1, itemId);
            smt3.setString(2, itemName);
            smt3.setInt(3, quantity);
            smt3.setDouble(4, price);
            smt3.setString(5, mfd);
            smt3.setString(6, exp);
            smt3.setString(7, batchNo);

            int rowsAffected = smt3.executeUpdate();
            if (rowsAffected == 1) {
                JOptionPane.showMessageDialog(this, "Product successfully added.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                TextBox1.setText("");
                TextBox2.setText("");
                TextBox3.setText("");
                TextBox4.setText("");
                TextBox5.setText("");
                TextBox6.setText("");
                TextBox7.setText("");
                TextBox1.requestFocusInWindow();
            } else {
                JOptionPane.showMessageDialog(this, "The product could not be saved. Please try again.",
                        "Save Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (java.sql.SQLIntegrityConstraintViolationException dup) {
            JOptionPane.showMessageDialog(this, "A product with this Item ID already exists.",
                    "Duplicate Item ID", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred while saving the product.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                con.close();
            } catch (Exception closeEx) {
                // ignore errors while closing
            }
        }
    }//GEN-LAST:event_jButton1MouseClicked

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked
        this.setVisible(false);
        mainFrame mm=new mainFrame();
        mm.setVisible(true); 
    }//GEN-LAST:event_jButton2MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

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
                new addproduct().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TextBox1;
    private javax.swing.JTextField TextBox2;
    private javax.swing.JTextField TextBox3;
    private javax.swing.JTextField TextBox4;
    private javax.swing.JTextField TextBox5;
    private javax.swing.JTextField TextBox6;
    private javax.swing.JTextField TextBox7;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}
