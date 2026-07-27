/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MainFiles;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Chatush Raj
 */
public class Searchproduct extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form SearchBook
     */
    public Searchproduct() {
        initComponents();
        AppTheme.styleTable(table);
        setTitle("Chatush Raj | Inventory Management System - Search Product");
        attachLiveTotalCalculation();
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleActionButton(jButton3);
        AppTheme.styleActionButton(jButton4);
        AppTheme.styleSecondaryButton(jButton2);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(Searchproduct.this);
            }
        });
    }

    /**
     * Recalculates the total price live as the user types in the quantity
     * or price-per-unit fields, instead of waiting for the field to lose
     * focus (MouseExited). This gives immediate feedback while typing.
     */
    private void attachLiveTotalCalculation() {
        javax.swing.event.DocumentListener liveTotalListener = new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateTotalPrice(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateTotalPrice(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateTotalPrice(); }
        };
        jTextField3.getDocument().addDocumentListener(liveTotalListener); // quantity
        jTextField4.getDocument().addDocumentListener(liveTotalListener); // price per unit
    }

    /**
     * Computes quantity * price and shows the result in the Total Price
     * field. Leaves the field blank (rather than showing an error) while
     * the user is still typing an incomplete number.
     */
    private void updateTotalPrice() {
        try {
            double qty = Double.parseDouble(jTextField3.getText().trim());
            double price = Double.parseDouble(jTextField4.getText().trim());
            jTextField5.setText(String.format("%.2f", qty * price));
        } catch (Exception e) {
            jTextField5.setText("");
        }
    }

    /**
     * Builds this screen's layout by hand (toolbar + search bar + table
     * card + add-to-cart form card) instead of NetBeans GroupLayout. All
     * original component fields and event handlers are preserved so every
     * search, double-click, and add-to-cart action still works exactly as
     * before. Because this is now hand-written, this screen is no longer
     * paired with a NetBeans .form file for drag-and-drop editing.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        bid = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 640));

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "item_id", "item_name", "quntatity", "price", "mfd", "exp", "batchno"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(1).setMinWidth(120);
            table.getColumnModel().getColumn(3).setMinWidth(20);
            table.getColumnModel().getColumn(4).setMinWidth(140);
            table.getColumnModel().getColumn(5).setMinWidth(150);
            table.getColumnModel().getColumn(6).setMinWidth(40);
        }

        // --- Toolbar (title + back + view cart) ---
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
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        jLabel1.setText("Search Product");
        jLabel1.setForeground(AppTheme.PRIMARY_DARK);
        jLabel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 0, 0));

        javax.swing.JPanel toolbarLeft = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        toolbarLeft.setOpaque(false);
        toolbarLeft.add(jButton2);
        toolbarLeft.add(jLabel1);

        jButton4.setText("View Cart");
        jButton4.setIcon(AppIcons.cart(16, java.awt.Color.WHITE));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        toolbar.add(toolbarLeft, java.awt.BorderLayout.WEST);
        toolbar.add(jButton4, java.awt.BorderLayout.EAST);

        // --- Search bar card ---
        AppTheme.RoundedPanel searchCard = new AppTheme.RoundedPanel();
        searchCard.setLayout(new java.awt.BorderLayout(12, 0));
        searchCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jLabel2.setText("Search by Item ID or Item Name");
        jLabel2.setForeground(AppTheme.TEXT_MUTED);

        bid.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        bid.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(AppTheme.BORDER, 1, true),
                javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        jButton1.setText("Search");
        jButton1.setIcon(AppIcons.search(16, java.awt.Color.WHITE));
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

        javax.swing.JPanel searchRow = new javax.swing.JPanel(new java.awt.BorderLayout(10, 0));
        searchRow.setOpaque(false);
        searchRow.add(bid, java.awt.BorderLayout.CENTER);
        searchRow.add(jButton1, java.awt.BorderLayout.EAST);

        javax.swing.JPanel searchStack = new javax.swing.JPanel();
        searchStack.setOpaque(false);
        searchStack.setLayout(new javax.swing.BoxLayout(searchStack, javax.swing.BoxLayout.Y_AXIS));
        jLabel2.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        searchRow.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        searchStack.add(jLabel2);
        searchStack.add(javax.swing.Box.createVerticalStrut(6));
        searchStack.add(searchRow);
        searchCard.add(searchStack, java.awt.BorderLayout.CENTER);

        // --- Results table card ---
        AppTheme.RoundedPanel tableCard = new AppTheme.RoundedPanel();
        tableCard.setLayout(new java.awt.BorderLayout());
        tableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 4, 4, 4));
        tableCard.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        // --- Add to cart form card ---
        AppTheme.RoundedPanel formCard = new AppTheme.RoundedPanel();
        formCard.setLayout(new java.awt.GridBagLayout());
        formCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));

        javax.swing.JLabel formTitle = new javax.swing.JLabel("Add to Cart");
        formTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        formTitle.setForeground(AppTheme.PRIMARY_DARK);

        jLabel4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel4.setText("Item ID");
        jLabel4.setForeground(AppTheme.TEXT_MUTED);
        jTextField1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel5.setText("Item Name");
        jLabel5.setForeground(AppTheme.TEXT_MUTED);
        jTextField2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel8.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel8.setText("Quantity (in lit/kg)");
        jLabel8.setForeground(AppTheme.TEXT_MUTED);
        jTextField3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        jTextField3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextField3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jTextField3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jTextField3MouseExited(evt);
            }
        });
        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel9.setText("Price Per Unit");
        jLabel9.setForeground(AppTheme.TEXT_MUTED);
        jTextField4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        jLabel6.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        jLabel6.setText("Total Price");
        jLabel6.setForeground(AppTheme.TEXT_MUTED);
        jTextField5.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        jTextField5.setEditable(false);
        jTextField5.setForeground(AppTheme.SUCCESS);

        for (javax.swing.JTextField tf : new javax.swing.JTextField[]{jTextField1, jTextField2, jTextField3, jTextField4, jTextField5}) {
            tf.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(AppTheme.BORDER, 1, true),
                    javax.swing.BorderFactory.createEmptyBorder(7, 9, 7, 9)));
        }

        jButton3.setText("Add to Cart");
        jButton3.setIcon(AppIcons.addPlus(16, java.awt.Color.WHITE));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        java.awt.GridBagConstraints fc = new java.awt.GridBagConstraints();
        fc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        fc.insets = new java.awt.Insets(0, 0, 4, 18);
        fc.weightx = 1;

        fc.gridx = 0; fc.gridy = 0; fc.gridwidth = 4;
        fc.insets = new java.awt.Insets(0, 0, 12, 0);
        formCard.add(formTitle, fc);

        fc.gridwidth = 1;
        fc.insets = new java.awt.Insets(0, 0, 4, 18);
        fc.gridx = 0; fc.gridy = 1; formCard.add(jLabel4, fc);
        fc.gridx = 1; formCard.add(jLabel5, fc);
        fc.gridx = 2; formCard.add(jLabel8, fc);
        fc.gridx = 3; formCard.add(jLabel9, fc);

        fc.insets = new java.awt.Insets(0, 0, 14, 18);
        fc.gridx = 0; fc.gridy = 2; formCard.add(jTextField1, fc);
        fc.gridx = 1; formCard.add(jTextField2, fc);
        fc.gridx = 2; formCard.add(jTextField3, fc);
        fc.gridx = 3; formCard.add(jTextField4, fc);

        fc.insets = new java.awt.Insets(0, 0, 4, 18);
        fc.gridx = 0; fc.gridy = 3; formCard.add(jLabel6, fc);
        fc.insets = new java.awt.Insets(0, 0, 0, 18);
        fc.gridx = 0; fc.gridy = 4; formCard.add(jTextField5, fc);

        java.awt.GridBagConstraints btnConstraints = new java.awt.GridBagConstraints();
        btnConstraints.gridx = 3;
        btnConstraints.gridy = 4;
        btnConstraints.anchor = java.awt.GridBagConstraints.SOUTHEAST;
        formCard.add(jButton3, btnConstraints);

        // --- Assemble main layout ---
        javax.swing.JPanel centerStack = new javax.swing.JPanel();
        centerStack.setOpaque(false);
        centerStack.setLayout(new java.awt.BorderLayout(0, 12));
        centerStack.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 24, 20, 24));
        centerStack.add(searchCard, java.awt.BorderLayout.NORTH);
        centerStack.add(tableCard, java.awt.BorderLayout.CENTER);
        centerStack.add(formCard, java.awt.BorderLayout.SOUTH);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(toolbar, java.awt.BorderLayout.NORTH);
        getContentPane().add(centerStack, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        String searchTerm = bid.getText().trim();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        String query;
        boolean hasSearchTerm = !searchTerm.isEmpty();
        if (hasSearchTerm) {
            // Partial, case-insensitive match on either Item ID or Item Name.
            query = "SELECT item_id, item_name, quantity, price, mfd, exp, batchno FROM inventory "
                    + "WHERE LOWER(item_id) LIKE ? OR LOWER(item_name) LIKE ?";
        } else {
            // No search term entered - show the full product list.
            query = "SELECT item_id, item_name, quantity, price, mfd, exp, batchno FROM inventory";
        }

        Connection con = DBConnect.ConnectDb();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Could not connect to the database. Please try again later.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (PreparedStatement stmt = con.prepareStatement(query)) {

            if (hasSearchTerm) {
                String likePattern = "%" + searchTerm.toLowerCase() + "%";
                stmt.setString(1, likePattern);
                stmt.setString(2, likePattern);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("item_id");
                    String name = rs.getString("item_name");
                    String qty = rs.getString("quantity");
                    String price = rs.getString("price");
                    String mfd = rs.getString("mfd");
                    String exp = rs.getString("exp");
                    String batchno = rs.getString("batchno");

                    model.addRow(new Object[]{id, name, qty, price, mfd, exp, batchno});
                }
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No products matched your search.",
                        "No Results", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to search products. Please try again.",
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
 jTextField1.setText("");
 jTextField2.setText("");
 jTextField3.setText("");
 jTextField4.setText("");
 jTextField5.setText("");

 
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        int selectedRowIndex = table.getSelectedRow();
        if (selectedRowIndex < 0) {
            return; // nothing selected - nothing to fill in
        }
        jTextField1.setText(model.getValueAt(selectedRowIndex, 0).toString()); // Item ID
        jTextField2.setText(model.getValueAt(selectedRowIndex, 1).toString()); // Item Name
        jTextField3.setText(""); // quantity is entered manually by the user
        jTextField4.setText(model.getValueAt(selectedRowIndex, 3).toString()); // Price
        jTextField5.setText("");
    }//GEN-LAST:event_tableMouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
    this.setVisible(false);
         addtocart bc = new addtocart();
         bc.setVisible(true);   // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTextField3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField3MouseEntered
     
        
    }//GEN-LAST:event_jTextField3MouseEntered

    private void jTextField3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField3MouseClicked
           // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3MouseClicked

    private void jTextField3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField3MouseExited
        // Intentionally left as a no-op: the total price now updates live
        // while typing via a DocumentListener (see attachLiveTotalCalculation()),
        // rather than only when the mouse leaves the field.
    }//GEN-LAST:event_jTextField3MouseExited

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        String itemId = jTextField1.getText().trim();
        String itemName = jTextField2.getText().trim();
        String quantityText = jTextField3.getText().trim();
        String priceText = jTextField4.getText().trim();

        // --- Validation ---
        if (itemId.isEmpty() || itemName.isEmpty() || quantityText.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select a product and enter a quantity before adding to cart.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int requestedQty;
        double pricePerUnit;
        try {
            requestedQty = Integer.parseInt(quantityText);
            pricePerUnit = Double.parseDouble(priceText);
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this,
                    "Quantity must be a whole number and Price must be a valid number.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (requestedQty <= 0) {
            JOptionPane.showMessageDialog(this, "Quantity must be greater than zero.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String totalPriceText = jTextField5.getText().trim();
        double totalPrice = requestedQty * pricePerUnit;
        if (!totalPriceText.isEmpty()) {
            try {
                totalPrice = Double.parseDouble(totalPriceText);
            } catch (NumberFormatException ignored) {
                // fall back to the computed total above
            }
        }

        try (Connection con = DBConnect.ConnectDb()) {
            if (con == null) {
                JOptionPane.showMessageDialog(this, "Could not connect to the database. Please try again later.",
                        "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // --- Stock validation before adding to cart ---
            int availableStock;
            String stockQuery = "SELECT quantity FROM inventory WHERE item_id = ?";
            try (PreparedStatement stockStmt = con.prepareStatement(stockQuery)) {
                stockStmt.setString(1, itemId);
                try (ResultSet rs = stockStmt.executeQuery()) {
                    if (!rs.next()) {
                        JOptionPane.showMessageDialog(this, "This item could not be found in inventory.",
                                "Item Not Found", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    availableStock = rs.getInt("quantity");
                }
            }

            if (requestedQty > availableStock) {
                JOptionPane.showMessageDialog(this,
                        "Not enough stock available. In stock: " + availableStock + ", Requested: " + requestedQty + ".",
                        "Insufficient Stock", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // --- Insert into cart ---
            String insertSql = "INSERT INTO cart (item_id, item_name, quantity, price, totprice) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement insertStmt = con.prepareStatement(insertSql)) {
                insertStmt.setString(1, itemId);
                insertStmt.setString(2, itemName);
                insertStmt.setInt(3, requestedQty);
                insertStmt.setDouble(4, pricePerUnit);
                insertStmt.setDouble(5, totalPrice);

                int rowsAffected = insertStmt.executeUpdate();
                if (rowsAffected == 1) {
                    JOptionPane.showMessageDialog(this, "Product successfully added to cart.",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                    jTextField1.setText("");
                    jTextField2.setText("");
                    jTextField3.setText("");
                    jTextField4.setText("");
                    jTextField5.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "The item could not be added to the cart. Please try again.",
                            "Add to Cart Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred while adding to the cart.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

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
                new Searchproduct().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField bid;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
