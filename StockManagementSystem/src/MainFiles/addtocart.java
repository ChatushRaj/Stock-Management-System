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
public class addtocart extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form addtocart
     */
    String roll;
    public addtocart() {
        initComponents();
        AppTheme.styleTable(table2);
        setTitle("Chatush Raj | Inventory Management System - Cart & Checkout");
        roll="";
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleActionButton(jButton3);
        AppTheme.styleSecondaryButton(jButton2);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(addtocart.this);
                jButton1ActionPerformed(null); // show the current cart straight away
            }
        });
    }

    /**
     * Builds this screen's layout by hand (toolbar + table card + summary
     * card) instead of NetBeans GroupLayout. All original component fields
     * and event handlers are preserved so refresh/back/checkout still work
     * exactly as before. Because this is now hand-written, this screen is
     * no longer paired with a NetBeans .form file for drag-and-drop editing.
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
                "item_id", "item_name", "quantity", "unit price", "total price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(table2);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        if (table2.getColumnModel().getColumnCount() > 0) {
            table2.getColumnModel().getColumn(1).setMinWidth(140);
        }

        // --- Toolbar ---
        javax.swing.JPanel toolbar = new javax.swing.JPanel(new java.awt.BorderLayout());
        toolbar.setOpaque(false);
        toolbar.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 24, 10, 24));

        jButton2.setText("Back");
        jButton2.setIcon(AppIcons.back(16, AppTheme.TEXT_PRIMARY));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.JLabel heading = new javax.swing.JLabel("Cart & Checkout");
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(AppTheme.PRIMARY_DARK);
        heading.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 0, 0));

        javax.swing.JPanel toolbarLeft = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        toolbarLeft.setOpaque(false);
        toolbarLeft.add(jButton2);
        toolbarLeft.add(heading);

        jButton1.setText("Refresh Cart");
        jButton1.setIcon(AppIcons.cart(16, java.awt.Color.WHITE));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        toolbar.add(toolbarLeft, java.awt.BorderLayout.WEST);
        toolbar.add(jButton1, java.awt.BorderLayout.EAST);

        // --- Table card ---
        AppTheme.RoundedPanel tableCard = new AppTheme.RoundedPanel();
        tableCard.setLayout(new java.awt.BorderLayout());
        tableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 4, 4, 4));
        tableCard.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        // --- Summary / checkout card ---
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

        jButton3.setText("Proceed to Bill");
        jButton3.setIcon(AppIcons.approveCheck(16, java.awt.Color.WHITE));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.JPanel checkoutBtnWrap = new javax.swing.JPanel(new java.awt.BorderLayout());
        checkoutBtnWrap.setOpaque(false);
        checkoutBtnWrap.add(jButton3, java.awt.BorderLayout.SOUTH);

        summaryCard.add(totalsStack, java.awt.BorderLayout.WEST);
        summaryCard.add(checkoutBtnWrap, java.awt.BorderLayout.EAST);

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

        String query = "SELECT item_id, item_name, quantity, price, totprice FROM cart";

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

                model.addRow(new Object[]{id, name, qty, price, lineTotal});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to load the cart. Please try again.",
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
        Searchproduct mm=new Searchproduct();
        mm.setVisible(true);       // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        workWithDatabase();
    }//GEN-LAST:event_jButton3ActionPerformed

    /**
     * Checks out the entire cart: validates that enough stock is available
     * for every item in the cart, then atomically deducts inventory,
     * copies the cart into the bill table, and clears the cart.
     * All changes happen in a single transaction so a problem partway
     * through (e.g. insufficient stock) leaves the database unchanged.
     */
    public void workWithDatabase() {
        DefaultTableModel model = (DefaultTableModel) table2.getModel();
        int rowCount = model.getRowCount();

        if (rowCount == 0) {
            JOptionPane.showMessageDialog(this, "Your cart is empty. Add items before checking out.",
                    "Cart Empty", JOptionPane.WARNING_MESSAGE);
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

            String selectQtySql = "SELECT quantity FROM inventory WHERE item_id = ? FOR UPDATE";
            String updateQtySql = "UPDATE inventory SET quantity = ? WHERE item_id = ?";

            // First pass: validate every item has enough stock before changing anything.
            for (int i = 0; i < rowCount; i++) {
                String itemId = model.getValueAt(i, 0).toString();
                int requestedQty = Integer.parseInt(model.getValueAt(i, 2).toString());

                try (PreparedStatement selectStmt = con.prepareStatement(selectQtySql)) {
                    selectStmt.setString(1, itemId);
                    try (ResultSet rs = selectStmt.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            JOptionPane.showMessageDialog(this,
                                    "Item " + itemId + " no longer exists in inventory. Checkout cancelled.",
                                    "Checkout Failed", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        int availableQty = rs.getInt("quantity");
                        if (availableQty < requestedQty) {
                            con.rollback();
                            JOptionPane.showMessageDialog(this,
                                    "Not enough stock for item " + itemId + ". Available: " + availableQty
                                            + ", Requested: " + requestedQty + ". Checkout cancelled.",
                                    "Insufficient Stock", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
            }

            // Second pass: everything validated, now actually deduct stock.
            for (int i = 0; i < rowCount; i++) {
                String itemId = model.getValueAt(i, 0).toString();
                int requestedQty = Integer.parseInt(model.getValueAt(i, 2).toString());

                try (PreparedStatement selectStmt = con.prepareStatement(selectQtySql)) {
                    selectStmt.setString(1, itemId);
                    try (ResultSet rs = selectStmt.executeQuery()) {
                        rs.next();
                        int availableQty = rs.getInt("quantity");
                        try (PreparedStatement updateStmt = con.prepareStatement(updateQtySql)) {
                            updateStmt.setInt(1, availableQty - requestedQty);
                            updateStmt.setString(2, itemId);
                            updateStmt.executeUpdate();
                        }
                    }
                }
            }

            int invoiceNo;
            try (Statement invoiceStmt = con.createStatement();
                 ResultSet invoiceRs = invoiceStmt.executeQuery("SELECT COALESCE(MAX(invoice_no), 0) + 1 AS next_invoice FROM bill")) {
                invoiceRs.next();
                invoiceNo = invoiceRs.getInt("next_invoice");
            }

            try (PreparedStatement billStmt = con.prepareStatement(
                    "INSERT INTO bill (item_id, item_name, quantity, price, totprice, invoice_no) "
                            + "SELECT item_id, item_name, quantity, price, totprice, ? FROM cart")) {
                billStmt.setInt(1, invoiceNo);
                billStmt.executeUpdate();
            }

            try (Statement clearStmt = con.createStatement()) {
                clearStmt.executeUpdate("DELETE FROM cart");
            }

            con.commit();

            JOptionPane.showMessageDialog(this, "Checkout completed successfully.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            this.setVisible(false);
            bill mm = new bill();
            mm.setVisible(true);

        } catch (Exception e) {
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException rollbackEx) {
                // best-effort rollback; nothing more we can do here
            }
            JOptionPane.showMessageDialog(this, "Checkout failed and no changes were made. Please try again.",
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
                new addtocart().setVisible(true);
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
