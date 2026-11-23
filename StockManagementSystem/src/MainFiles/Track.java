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
public class Track extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form SearchBook
     */
    public Track() {
        initComponents();
        AppTheme.styleTable(table);
        setTitle("Chatush Raj | Inventory Management System - Track Sales");
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleSecondaryButton(jButton2);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(Track.this);
            }
        });
    }

    /**
     * Builds this screen's layout by hand (toolbar + search row + table
     * card) instead of NetBeans GroupLayout. All original component
     * fields and event handlers are preserved. Because this is now
     * hand-written, this screen is no longer paired with a NetBeans
     * .form file.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        bid = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 620));

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "billno", "item_id", "item_name", "quntatity", "price", "date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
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
            table.getColumnModel().getColumn(5).setMinWidth(150);
        }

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
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.JLabel heading = new javax.swing.JLabel("Track Sales");
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(AppTheme.PRIMARY_DARK);
        heading.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 0, 0));

        javax.swing.JPanel toolbarLeft = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        toolbarLeft.setOpaque(false);
        toolbarLeft.add(jButton2);
        toolbarLeft.add(heading);
        toolbar.add(toolbarLeft, java.awt.BorderLayout.WEST);

        // --- Search bar card ---
        AppTheme.RoundedPanel searchCard = new AppTheme.RoundedPanel();
        searchCard.setLayout(new java.awt.BorderLayout(12, 0));
        searchCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jLabel2.setText("Search by Date (YYYY-MM-DD)");
        jLabel2.setForeground(AppTheme.TEXT_MUTED);

        bid.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        bid.setToolTipText("e.g. 2026-07-24");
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

        // --- Table card ---
        AppTheme.RoundedPanel tableCard = new AppTheme.RoundedPanel();
        tableCard.setLayout(new java.awt.BorderLayout());
        tableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 4, 4, 4));
        tableCard.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel centerStack = new javax.swing.JPanel();
        centerStack.setOpaque(false);
        centerStack.setLayout(new java.awt.BorderLayout(0, 12));
        centerStack.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 24, 20, 24));
        centerStack.add(searchCard, java.awt.BorderLayout.NORTH);
        centerStack.add(tableCard, java.awt.BorderLayout.CENTER);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(toolbar, java.awt.BorderLayout.NORTH);
        getContentPane().add(centerStack, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }


    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        String searchDate = bid.getText().trim();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // clear existing rows so repeated searches don't duplicate data

        if (searchDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a date to search sales for.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String query = "SELECT invoice_no, item_id, item_name, quantity, price, date FROM bill WHERE DATE(date) = ?";

        Connection con = DBConnect.ConnectDb();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Could not connect to the database. Please try again later.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, searchDate);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String billNo = rs.getString("invoice_no");
                    String id = rs.getString("item_id");
                    String name = rs.getString("item_name");
                    String qty = rs.getString("quantity");
                    String price = rs.getString("price");
                    String date = rs.getString("date");

                    model.addRow(new Object[]{billNo, id, name, qty, price, date});
                }
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No sales were found for that date.",
                        "No Results", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to load sales data. Please try again.",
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

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        

    }//GEN-LAST:event_tableMouseClicked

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
                new Track().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField bid;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
