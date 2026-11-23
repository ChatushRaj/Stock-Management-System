/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MainFiles;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Chatush Raj
 */
public class Inventory extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form SearchBook
     */
    public Inventory() {
        initComponents();
        AppTheme.styleTable(table);
        setTitle("Chatush Raj | Inventory Management System - Inventory");
        AppTheme.styleSurface(getContentPane());
        AppTheme.styleActionButton(jButton1);
        AppTheme.styleSecondaryButton(jButton2);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AppTheme.fadeIn(Inventory.this);
                loadInventory();
            }
        });
    }

    /**
     * Builds this screen's layout by hand (toolbar + table card) instead
     * of NetBeans GroupLayout. All original component fields and event
     * handlers are preserved. Because this is now hand-written, this
     * screen is no longer paired with a NetBeans .form file.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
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
                "Item_Id", "item_name", "quantity", "price", "mfd", "exp", "batchno"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(table);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder());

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

        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        jLabel2.setText("Inventory");
        jLabel2.setForeground(AppTheme.PRIMARY_DARK);
        jLabel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 0, 0));

        javax.swing.JPanel toolbarLeft = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        toolbarLeft.setOpaque(false);
        toolbarLeft.add(jButton2);
        toolbarLeft.add(jLabel2);

        jLabel3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabel3.setForeground(AppTheme.TEXT_MUTED);
        jLabel3.setText("Current stock levels across all products");

        javax.swing.JPanel toolbarTextStack = new javax.swing.JPanel();
        toolbarTextStack.setOpaque(false);
        toolbarTextStack.setLayout(new javax.swing.BoxLayout(toolbarTextStack, javax.swing.BoxLayout.Y_AXIS));

        jButton1.setText("Refresh");
        jButton1.setIcon(AppIcons.inventoryBox(16, java.awt.Color.WHITE));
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

        toolbar.add(toolbarLeft, java.awt.BorderLayout.WEST);
        toolbar.add(jButton1, java.awt.BorderLayout.EAST);

        // --- Table card ---
        AppTheme.RoundedPanel tableCard = new AppTheme.RoundedPanel();
        tableCard.setLayout(new java.awt.BorderLayout());
        tableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 4, 4, 4));
        tableCard.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel centerWrap = new javax.swing.JPanel(new java.awt.BorderLayout(0, 8));
        centerWrap.setOpaque(false);
        centerWrap.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 24, 20, 24));
        centerWrap.add(jLabel3, java.awt.BorderLayout.NORTH);
        centerWrap.add(tableCard, java.awt.BorderLayout.CENTER);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(toolbar, java.awt.BorderLayout.NORTH);
        getContentPane().add(centerWrap, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked
       this.setVisible(false);
        mainFrame mm=new mainFrame();
        mm.setVisible(true);  
    }//GEN-LAST:event_jButton2MouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        // Refresh is handled by jButton1ActionPerformed (works for mouse and keyboard).
    }//GEN-LAST:event_jButton1MouseClicked

    /** Loads every inventory row into the table. Called when the window opens and on Refresh. */
    private void loadInventory() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // clear existing rows so refreshing doesn't duplicate data

        String query = "SELECT item_id, item_name, quantity, price, mfd, exp, batchno FROM inventory";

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
                String mfd = rs.getString("mfd");
                String exp = rs.getString("exp");
                String batchno = rs.getString("batchno");

                model.addRow(new Object[]{id, name, qty, price, mfd, exp, batchno});
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No inventory records were found.",
                        "Inventory Empty", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to load inventory data. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                con.close();
            } catch (Exception closeEx) {
                // ignore errors while closing
            }
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        loadInventory();
    }//GEN-LAST:event_jButton1ActionPerformed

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
                new Inventory().setVisible(true);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
