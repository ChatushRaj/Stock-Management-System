/*
 * Copyright (c) 2026 Chatush Raj Thotamsetty. All rights reserved.
 * Not licensed for reuse - see LICENSE in the repository root.
 */
package MainFiles;

import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JTable;


/**
 *
 * @author Chatush Raj
 */
public class bill extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form bill
     */
    public bill() {
        initComponents();
        AppTheme.styleTable(jTable1);
        setTitle("Chatush Raj | Inventory Management System - Invoice");
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleSecondaryButton(jButton2);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(bill.this);
                loadInvoice(false);
            }
        });
    }
    

    /**
     * Builds this screen's layout by hand (toolbar + invoice info card +
     * table card + totals) instead of NetBeans GroupLayout. All original
     * component fields and event handlers are preserved so printing still
     * works exactly as before. Because this is now hand-written, this
     * screen is no longer paired with a NetBeans .form file.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 620));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item_id", "Item_name", "Quantity", "price", "total_price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(1).setMinWidth(140);
        }

        // --- Toolbar ---
        javax.swing.JPanel toolbar = new javax.swing.JPanel(new java.awt.BorderLayout());
        toolbar.setOpaque(false);
        toolbar.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 24, 10, 24));

        jButton2.setText("Home");
        jButton2.setIcon(AppIcons.home(16, AppTheme.TEXT_PRIMARY));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.JLabel heading = new javax.swing.JLabel("Invoice");
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(AppTheme.PRIMARY_DARK);
        heading.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 0, 0));

        javax.swing.JPanel toolbarLeft = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        toolbarLeft.setOpaque(false);
        toolbarLeft.add(jButton2);
        toolbarLeft.add(heading);

        jButton1.setText("Generate & Print Invoice");
        jButton1.setIcon(AppIcons.approveCheck(16, java.awt.Color.WHITE));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        toolbar.add(toolbarLeft, java.awt.BorderLayout.WEST);
        toolbar.add(jButton1, java.awt.BorderLayout.EAST);

        // --- Invoice info card (bill no / date) ---
        AppTheme.RoundedPanel infoCard = new AppTheme.RoundedPanel();
        infoCard.setLayout(new java.awt.GridLayout(1, 2, 20, 0));
        infoCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel1.setText("Bill No.");
        jLabel1.setForeground(AppTheme.TEXT_MUTED);
        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        jLabel2.setForeground(AppTheme.TEXT_PRIMARY);

        javax.swing.JPanel billNoStack = new javax.swing.JPanel();
        billNoStack.setOpaque(false);
        billNoStack.setLayout(new javax.swing.BoxLayout(billNoStack, javax.swing.BoxLayout.Y_AXIS));
        billNoStack.add(jLabel1);
        billNoStack.add(jLabel2);

        jLabel3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel3.setText("Date");
        jLabel3.setForeground(AppTheme.TEXT_MUTED);
        jLabel4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        jLabel4.setForeground(AppTheme.TEXT_PRIMARY);

        javax.swing.JPanel dateStack = new javax.swing.JPanel();
        dateStack.setOpaque(false);
        dateStack.setLayout(new javax.swing.BoxLayout(dateStack, javax.swing.BoxLayout.Y_AXIS));
        dateStack.add(jLabel3);
        dateStack.add(jLabel4);

        infoCard.add(billNoStack);
        infoCard.add(dateStack);

        // --- Table card ---
        AppTheme.RoundedPanel tableCard = new AppTheme.RoundedPanel();
        tableCard.setLayout(new java.awt.BorderLayout());
        tableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 4, 4, 4));
        tableCard.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        // --- Total summary card ---
        AppTheme.RoundedPanel totalCard = new AppTheme.RoundedPanel();
        totalCard.setLayout(new java.awt.BorderLayout());
        totalCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));

        jLabel5.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jLabel5.setText("Total Amount");
        jLabel5.setForeground(AppTheme.TEXT_MUTED);
        jLabel6.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        jLabel6.setForeground(AppTheme.SUCCESS);
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        totalCard.add(jLabel5, java.awt.BorderLayout.WEST);
        totalCard.add(jLabel6, java.awt.BorderLayout.EAST);

        // --- Assemble ---
        javax.swing.JPanel centerStack = new javax.swing.JPanel();
        centerStack.setOpaque(false);
        centerStack.setLayout(new java.awt.BorderLayout(0, 12));
        centerStack.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 24, 20, 24));

        javax.swing.JPanel topInfo = new javax.swing.JPanel(new java.awt.BorderLayout(0, 12));
        topInfo.setOpaque(false);
        topInfo.add(infoCard, java.awt.BorderLayout.NORTH);

        centerStack.add(topInfo, java.awt.BorderLayout.NORTH);
        centerStack.add(tableCard, java.awt.BorderLayout.CENTER);
        centerStack.add(totalCard, java.awt.BorderLayout.SOUTH);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(toolbar, java.awt.BorderLayout.NORTH);
        getContentPane().add(centerStack, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (!loadInvoice(true)) {
            return;
        }
        MessageFormat header = new MessageFormat("Invoice Print");
        MessageFormat footer = new MessageFormat("Page");
        try {
            jTable1.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            Logger.getLogger(bill.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "The bill could not be printed. Please check your printer settings.",
                    "Print Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * Loads the most recent invoice into the table and fills in the bill
     * number, date and total. Called when the window opens and before printing.
     *
     * @param warnIfEmpty show a message when no invoice exists yet
     * @return true if an invoice was loaded
     */
    private boolean loadInvoice(boolean warnIfEmpty) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // clear existing rows so repeated prints don't duplicate data

        String query = "SELECT item_id, item_name, quantity, price, totprice, invoice_no, date "
                + "FROM bill WHERE invoice_no = (SELECT MAX(invoice_no) FROM bill) "
                + "ORDER BY biilno";

        Connection con = DBConnect.ConnectDb();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Could not connect to the database. Please try again later.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean first = true;
            while (rs.next()) {
                String id = rs.getString("item_id");
                String name = rs.getString("item_name");
                String qty = rs.getString("quantity");
                String price = rs.getString("price");
                String lineTotal = rs.getString("totprice");

                if (first) {
                    jLabel2.setText(rs.getString("invoice_no"));
                    jLabel4.setText(rs.getString("date"));
                    first = false;
                }
                model.addRow(new Object[]{id, name, qty, price, lineTotal});
            }

            if (model.getRowCount() == 0) {
                jLabel2.setText("");
                jLabel4.setText("");
                if (warnIfEmpty) {
                    JOptionPane.showMessageDialog(this, "No invoice has been generated yet.",
                            "No Invoice", JOptionPane.INFORMATION_MESSAGE);
                }
                return false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to load the bill. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        } finally {
            try {
                con.close();
            } catch (Exception closeEx) {
                // ignore errors while closing
            }
        }

        double sum = 0;
        for (int i = 0; i < jTable1.getRowCount(); i++) {
            try {
                sum += Double.parseDouble(jTable1.getValueAt(i, 4).toString());
            } catch (NumberFormatException ignored) {
                // skip any malformed row total rather than crashing the bill
            }
        }
        jLabel6.setText(String.format("%.2f", sum));
        return true;
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
this.setVisible(false);
        mainFrame mm=new mainFrame();
        mm.setVisible(true);        // TODO add your handling code here:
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
                new bill().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
