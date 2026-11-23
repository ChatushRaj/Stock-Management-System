/*
 * Copyright (c) 2026 Chatush Raj Thotamsetty. All rights reserved.
 * Not licensed for reuse - see LICENSE in the repository root.
 */
package MainFiles;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Chatush Raj
 */
public class supplierapprove extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form addtocart
     */
    String roll;
    public supplierapprove() {
        initComponents();
        AppTheme.styleTable(table2);
        setTitle("Chatush Raj | Inventory Management System - Approve Purchase Requests");
        roll="";
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleActionButton(jButton3);
        AppTheme.styleSecondaryButton(jButton2);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(supplierapprove.this);
                jButton1ActionPerformed(null); // load pending purchase requests
            }
        });
    }

    /**
     * Builds this screen's layout by hand (toolbar + table card + summary
     * card) instead of NetBeans GroupLayout. All original component
     * fields and event handlers are preserved. Because this is now
     * hand-written, this screen is no longer paired with a NetBeans
     * .form file.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        table2 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 620));

        table2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "item_id", "item_name", "quantity", "unit price", "total price", "requested on"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(table2);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder());

        // --- Toolbar ---
        javax.swing.JPanel toolbar = new javax.swing.JPanel(new java.awt.BorderLayout());
        toolbar.setOpaque(false);
        toolbar.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 24, 10, 24));

        javax.swing.JLabel heading = new javax.swing.JLabel("Approve Purchase Requests");
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(AppTheme.PRIMARY_DARK);

        jButton2.setText("Logout");
        jButton2.setIcon(AppIcons.logout(16, java.awt.Color.WHITE));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton1.setText("View Orders");
        jButton1.setIcon(AppIcons.cart(16, java.awt.Color.WHITE));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.JPanel toolbarRight = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 0));
        toolbarRight.setOpaque(false);
        toolbarRight.add(jButton1);
        toolbarRight.add(jButton2);

        toolbar.add(heading, java.awt.BorderLayout.WEST);
        toolbar.add(toolbarRight, java.awt.BorderLayout.EAST);

        // --- Table card ---
        AppTheme.RoundedPanel tableCard = new AppTheme.RoundedPanel();
        tableCard.setLayout(new java.awt.BorderLayout());
        tableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 4, 4, 4));
        tableCard.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        // --- Summary / approve card ---
        AppTheme.RoundedPanel summaryCard = new AppTheme.RoundedPanel();
        summaryCard.setLayout(new java.awt.BorderLayout());
        summaryCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jLabel1.setText("Total Amount");
        jLabel1.setForeground(AppTheme.TEXT_MUTED);

        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        jLabel2.setForeground(AppTheme.SUCCESS);
        jLabel2.setText("0.00");

        javax.swing.JPanel totalsStack = new javax.swing.JPanel();
        totalsStack.setOpaque(false);
        totalsStack.setLayout(new javax.swing.BoxLayout(totalsStack, javax.swing.BoxLayout.Y_AXIS));
        totalsStack.add(jLabel1);
        totalsStack.add(jLabel2);

        jButton3.setText("Approve Selected Order");
        jButton3.setIcon(AppIcons.approveCheck(16, java.awt.Color.WHITE));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.JPanel approveBtnWrap = new javax.swing.JPanel(new java.awt.BorderLayout());
        approveBtnWrap.setOpaque(false);
        approveBtnWrap.add(jButton3, java.awt.BorderLayout.SOUTH);

        summaryCard.add(totalsStack, java.awt.BorderLayout.WEST);
        summaryCard.add(approveBtnWrap, java.awt.BorderLayout.EAST);

        // --- Assemble ---
        javax.swing.JPanel centerStack = new javax.swing.JPanel();
        centerStack.setOpaque(false);
        centerStack.setLayout(new java.awt.BorderLayout(0, 14));
        centerStack.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 24, 20, 24));
        centerStack.add(tableCard, java.awt.BorderLayout.CENTER);
        centerStack.add(summaryCard, java.awt.BorderLayout.SOUTH);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(toolbar, java.awt.BorderLayout.NORTH);
        getContentPane().add(centerStack, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        DefaultTableModel model = (DefaultTableModel) table2.getModel();
        model.setRowCount(0);

        String query = "SELECT item_id, item_name, quantity, price, totprice, date FROM purchase";

        Connection con = DBConnect.ConnectDb();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Could not connect to the database. Please try again later.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String id = rs.getString("item_id");
                String name = rs.getString("item_name");
                String qty = rs.getString("quantity");
                String price = rs.getString("price");
                String lineTotal = rs.getString("totprice");
                String requestedOn = rs.getString("date");

                model.addRow(new Object[]{id, name, qty, price, lineTotal, requestedOn});
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "There are no pending purchase requests.",
                        "No Pending Requests", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to load purchase requests. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } finally {
            try {
                con.close();
            } catch (Exception closeEx) {
                // ignore errors while closing
            }
        }

        double sum = 0;
        for (int i = 0; i < table2.getRowCount(); i++) {
            try {
                sum += Double.parseDouble(table2.getValueAt(i, 4).toString());
            } catch (NumberFormatException ignored) {
                // skip malformed row total rather than crashing the view
            }
        }
        jLabel2.setText(String.format("%.2f", sum));
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
this.setVisible(false);
       Slogin mm=new Slogin();
        mm.setVisible(true);       // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        workWithDatabase();
    }//GEN-LAST:event_jButton3ActionPerformed

    /**
     * Approves the selected pending purchase request: adds its quantity to
     * inventory stock, then removes the request from the purchase table so
     * it cannot be approved a second time. Both changes happen in a single
     * transaction so a failure partway through leaves the database unchanged.
     */
    public void workWithDatabase() {
        DefaultTableModel model = (DefaultTableModel) table2.getModel();
        int selectedRowIndex = table2.getSelectedRow();
        if (selectedRowIndex < 0) {
            JOptionPane.showMessageDialog(this, "Please select a purchase request to approve.",
                    "No Request Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String itemId = model.getValueAt(selectedRowIndex, 0).toString();
        int purchasedQty;
        try {
            purchasedQty = Integer.parseInt(model.getValueAt(selectedRowIndex, 2).toString());
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "This request has an invalid quantity and cannot be approved.",
                    "Invalid Data", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection con = null;
        try {
            con = DBConnect.ConnectDb();
            if (con == null) {
                JOptionPane.showMessageDialog(this, "Could not connect to the database. Please try again later.",
                        "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            con.setAutoCommit(false);

            int currentQty;
            try (PreparedStatement selectStmt = con.prepareStatement(
                    "SELECT quantity FROM inventory WHERE item_id = ?")) {
                selectStmt.setString(1, itemId);
                try (ResultSet rs = selectStmt.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        JOptionPane.showMessageDialog(this, "This item could not be found in inventory.",
                                "Item Not Found", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    currentQty = rs.getInt("quantity");
                }
            }

            int newQty = currentQty + purchasedQty;

            try (PreparedStatement updateStmt = con.prepareStatement(
                    "UPDATE inventory SET quantity = ? WHERE item_id = ?")) {
                updateStmt.setInt(1, newQty);
                updateStmt.setString(2, itemId);
                updateStmt.executeUpdate();
            }

            // Remove the request now that it has been fulfilled, so it can't be approved twice.
            try (PreparedStatement deleteStmt = con.prepareStatement(
                    "DELETE FROM purchase WHERE item_id = ? AND quantity = ? LIMIT 1")) {
                deleteStmt.setString(1, itemId);
                deleteStmt.setInt(2, purchasedQty);
                deleteStmt.executeUpdate();
            }

            con.commit();

            JOptionPane.showMessageDialog(this,
                    "Purchase request approved. Stock for " + itemId + " updated from " + currentQty + " to " + newQty + ".",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            // Refresh the pending-requests table so the approved row disappears.
            jButton1ActionPerformed(null);
        } catch (Exception e) {
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException rollbackEx) {
                // best-effort rollback
            }
            JOptionPane.showMessageDialog(this, "The request could not be approved. No changes were made.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException closeEx) {
                // ignore errors while closing
            }
        }
    }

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
                new supplierapprove().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable table2;
    // End of variables declaration//GEN-END:variables
}
