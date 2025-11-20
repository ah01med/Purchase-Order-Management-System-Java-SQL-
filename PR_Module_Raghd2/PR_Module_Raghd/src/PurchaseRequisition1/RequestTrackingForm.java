/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package PurchaseRequisition1;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;

import Dashbord.DashboardPanel;
import javax.swing.*; 
import java.io.*;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import java.awt.Color;
import sharing_utilities.Usershared;
import sharing_utilities.SessionUser;
import sharing_utilities.SharedPaths;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import suppliermanagement.SupplierManagementForm;

/**
 *
 * @author rs954
 */
public class RequestTrackingForm extends javax.swing.JFrame {

    /**
     * Creates new form RequestTrackingForm
     */
    public RequestTrackingForm() {
      initComponents();
    this.setSize(904, 589); 
    this.setLocationRelativeTo(null);

    // Load tables
    loadRequestsFromFile();
    loadPurchaseOrdersFromPRData();
    loadInventoryIntoRightTable();
    loadComboBoxData();

    // Populate form when clicking on PR table
    prTable.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        int selectedRow = prTable.getSelectedRow();
        if (selectedRow != -1) {
            DefaultTableModel model = (DefaultTableModel) prTable.getModel();
            Object desc = model.getValueAt(selectedRow, 1);
            Object date = model.getValueAt(selectedRow, 2);
            Object addr = model.getValueAt(selectedRow, 3);
            Object qty = model.getValueAt(selectedRow, 4);

            descriptionField1.setText(desc != null ? desc.toString() : "");
          
            addressField1.setText(addr != null ? addr.toString() : "");
            quantityField1.setText(qty != null ? qty.toString() : "");

            String prID = model.getValueAt(selectedRow, 0).toString(); 

            try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.PR_FILE))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data.length >= 11 && data[0].equals(prID)) {
                        jTextField1.setText(data[0]); // PR ID
                        jTextField2.setText(data[1]); // SM ID
                        jTextField3.setText(data[2]); // Item Code
                        comboitem.setSelectedItem(data[3]); // Item Name
                        jTextField5.setText(data[4]); // Quantity
                        jTextField11.setText(data[5]); // Delivery Date
                        jTextField6.setText(data[6]); // Supplier Code
                        suppliercombo.setSelectedItem(data[7]); // Supplier Name
                        jTextField8.setText(data[8]); // Supplier Email
                        jTextField9.setText(data[9]); // Requisition Date
                        jTextField10.setText(data[10]); // Status

                        DefaultTableModel tableModel = (DefaultTableModel) jTable2.getModel();
                        tableModel.setRowCount(0);
                        tableModel.addRow(data);

                        boolean isApproved = "Approved".equalsIgnoreCase(data[10]);
                        comboitem.setEnabled(!isApproved);
                        suppliercombo.setEnabled(!isApproved);
                        jTextField3.setEditable(!isApproved);
                        jTextField5.setEditable(!isApproved);
                        jTextField6.setEditable(!isApproved);
                        jTextField8.setEditable(!isApproved);
                        jTextField9.setEditable(!isApproved);
                        jTextField10.setEditable(!isApproved);
                        jTextField11.setEditable(!isApproved);
                        jButton1.setEnabled(!isApproved);
                    }
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
});
    comboitem.addActionListener(e -> {
    String selectedItem = (String) comboitem.getSelectedItem();
    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.INVENTORY_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 3 && parts[1].trim().equals(selectedItem)) {
                jTextField3.setText(parts[0]); // Item Code
                jTextField5.setText(parts[2]); // Quantity
                break;
            }
        }
    } catch (IOException ex) {
        ex.printStackTrace();
    }
});
searchField.addActionListener(e -> searchButton.doClick());
suppliercombo.addActionListener(e -> {
    String selectedSupplier = (String) suppliercombo.getSelectedItem();
    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.SUPPLIER_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 6 && parts[2].trim().equals(selectedSupplier)) {
                jTextField6.setText(parts[0]); // Supplier Code
                jTextField8.setText(parts[4]); // Supplier Email
                break;
            }
        }
    } catch (IOException ex) {
        ex.printStackTrace();
    }
});

    // Populate form when clicking on Inventory table
jTable1.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        int viewRow = jTable1.getSelectedRow();
        if (viewRow != -1) {
            int modelRow = jTable1.convertRowIndexToModel(viewRow);

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            String itemName = model.getValueAt(modelRow, 1).toString(); // Item Name
            String supplierID = model.getValueAt(modelRow, 3).toString(); // Supplier ID

            descriptionField1.setText(itemName);
            addressField1.setText(supplierID);
            quantityField1.setText("");  // Clear this so SM enters their own quantity
        }
    }
});
    
    
    
    
  
    // Add mouse listener for ExitLabel (X button)
    ExitLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    ExitLabel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            System.exit(0);  // Close the program immediately
        }
        @Override
        public void mouseEntered(MouseEvent e) {
            ExitLabel.setForeground(Color.RED);  // Change color on hover
        }
        @Override
        public void mouseExited(MouseEvent e) {
            ExitLabel.setForeground(new Color(247, 239, 211)); // Reset to original color
        }
    });

    // Add mouse listener for OffLabel (Logout button)
    OffLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    OffLabel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            int result = JOptionPane.showConfirmDialog(
                RequestTrackingForm.this,
                "Do you want to logout?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            if (result == JOptionPane.YES_OPTION) {
                // Put your logout logic here, currently it exits the program:
                System.exit(0);
                // Or redirect to login screen instead of closing the app
            }
        }
        @Override
        public void mouseEntered(MouseEvent e) {
            OffLabel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); // Hover effect
        }
        @Override
        public void mouseExited(MouseEvent e) {
            OffLabel.setBorder(null);
        }
    });


    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        ExitLabel = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        purchaseOrdersTable = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        requisitionDetailsTextArea = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField8 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jTextField10 = new javax.swing.JTextField();
        jTextField11 = new javax.swing.JTextField();
        comboitem = new javax.swing.JComboBox<>();
        suppliercombo = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        descriptionField1 = new javax.swing.JTextField();
        addressField1 = new javax.swing.JTextField();
        addRequestButton = new javax.swing.JButton();
        DeleteRequestButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        prTable = new javax.swing.JTable();
        ViewDetailsButton = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        quantityField1 = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        RequestTrackingButton = new javax.swing.JButton();
        InventoryMGButton = new javax.swing.JButton();
        SalesPurchaseButton = new javax.swing.JButton();
        DashboardPanelButton = new javax.swing.JButton();
        SupplierMGButton = new javax.swing.JButton();
        icon = new javax.swing.JLabel();
        OffLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(247, 239, 211));

        jPanel1.setBackground(new java.awt.Color(28, 59, 87));

        jLabel3.setFont(new java.awt.Font("Andalus", 0, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(247, 239, 211));
        jLabel3.setText("Omega Wholesale Sdn Bhd");

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/logo.jpg"))); // NOI18N

        ExitLabel.setFont(new java.awt.Font("Segoe UI Symbol", 0, 30)); // NOI18N
        ExitLabel.setForeground(new java.awt.Color(247, 239, 211));
        ExitLabel.setText("X");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(103, 103, 103)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 574, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 197, Short.MAX_VALUE)
                .addComponent(ExitLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel14)
                    .addContainerGap(830, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(ExitLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel14)
                    .addContainerGap(10, Short.MAX_VALUE)))
        );

        jPanel5.setBackground(new java.awt.Color(247, 239, 211));

        jLabel5.setFont(new java.awt.Font("Andalus", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(28, 59, 87));
        jLabel5.setText("Request Tracking");

        searchButton.setBackground(new java.awt.Color(146, 209, 172));
        searchButton.setFont(new java.awt.Font("Andalus", 1, 16)); // NOI18N
        searchButton.setForeground(new java.awt.Color(28, 59, 87));
        searchButton.setText("Search");
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });

        purchaseOrdersTable.setBackground(new java.awt.Color(19, 65, 88));
        purchaseOrdersTable.setForeground(new java.awt.Color(122, 200, 166));
        purchaseOrdersTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "RequestID", "Item", "Quantity", "Needed", "Supplier", "Email", "Status"
            }
        ));
        jScrollPane2.setViewportView(purchaseOrdersTable);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Purchase Orders", jPanel3);

        jPanel4.setForeground(new java.awt.Color(146, 209, 172));

        requisitionDetailsTextArea.setBackground(new java.awt.Color(19, 65, 88));
        requisitionDetailsTextArea.setColumns(20);
        requisitionDetailsTextArea.setForeground(new java.awt.Color(122, 200, 166));
        requisitionDetailsTextArea.setRows(5);
        jScrollPane3.setViewportView(requisitionDetailsTextArea);

        jButton1.setBackground(new java.awt.Color(28, 59, 87));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(146, 209, 172));
        jButton1.setText("Edit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jTable2.setBackground(new java.awt.Color(19, 65, 88));
        jTable2.setForeground(new java.awt.Color(122, 200, 166));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Pr ID", "Sales Manager ID", "Item Code", "Item Name", "Quantity", "Supplier Code", "Supplier Email", "Requisition Date", "Status", "Required Delivery Date"
            }
        ));
        jScrollPane5.setViewportView(jTable2);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(28, 59, 87));
        jLabel1.setText("Pr ID:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(28, 59, 87));
        jLabel2.setText("Sales Manager ID:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(28, 59, 87));
        jLabel4.setText("Item Code: ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(28, 59, 87));
        jLabel6.setText("Item Name: ");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(28, 59, 87));
        jLabel7.setText("Quantity: ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(28, 59, 87));
        jLabel8.setText("Supplier Code:");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(28, 59, 87));
        jLabel15.setText("Required Delivery Date: ");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(28, 59, 87));
        jLabel16.setText("Supplier Name: ");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(28, 59, 87));
        jLabel17.setText("Supplier Email:");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(28, 59, 87));
        jLabel18.setText("Requisition Date: ");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(28, 59, 87));
        jLabel19.setText("Status: ");

        jTextField1.setBackground(new java.awt.Color(19, 65, 88));
        jTextField1.setForeground(new java.awt.Color(250, 245, 216));

        jTextField2.setBackground(new java.awt.Color(19, 65, 88));
        jTextField2.setForeground(new java.awt.Color(250, 245, 216));

        jTextField3.setBackground(new java.awt.Color(19, 65, 88));
        jTextField3.setForeground(new java.awt.Color(250, 245, 216));

        jTextField5.setBackground(new java.awt.Color(19, 65, 88));
        jTextField5.setForeground(new java.awt.Color(250, 245, 216));

        jTextField6.setBackground(new java.awt.Color(19, 65, 88));
        jTextField6.setForeground(new java.awt.Color(250, 245, 216));

        jTextField8.setBackground(new java.awt.Color(19, 65, 88));
        jTextField8.setForeground(new java.awt.Color(250, 245, 216));

        jTextField9.setBackground(new java.awt.Color(19, 65, 88));
        jTextField9.setForeground(new java.awt.Color(250, 245, 216));
        jTextField9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField9ActionPerformed(evt);
            }
        });

        jTextField10.setBackground(new java.awt.Color(19, 65, 88));
        jTextField10.setForeground(new java.awt.Color(250, 245, 216));

        jTextField11.setBackground(new java.awt.Color(19, 65, 88));
        jTextField11.setForeground(new java.awt.Color(250, 245, 216));

        comboitem.setBackground(new java.awt.Color(19, 65, 88));
        comboitem.setForeground(new java.awt.Color(250, 245, 216));
        comboitem.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        suppliercombo.setBackground(new java.awt.Color(19, 65, 88));
        suppliercombo.setForeground(new java.awt.Color(250, 245, 216));
        suppliercombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 594, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(comboitem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel17)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel16)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(suppliercombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel15)
                                        .addGap(31, 31, 31))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(52, 52, 52))))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel19)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel18)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addComponent(jScrollPane5))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(jLabel8)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTextField6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel16)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(suppliercombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(jLabel17)
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel18)
                            .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboitem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel19)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jButton1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Requisition View", jPanel4);

        jLabel12.setFont(new java.awt.Font("Andalus", 1, 16)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(28, 59, 87));
        jLabel12.setText("Description:");

        jLabel11.setFont(new java.awt.Font("Andalus", 1, 16)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(28, 59, 87));
        jLabel11.setText("Supplier Name");

        descriptionField1.setBackground(new java.awt.Color(19, 65, 88));
        descriptionField1.setForeground(new java.awt.Color(250, 245, 216));

        addressField1.setBackground(new java.awt.Color(19, 65, 88));
        addressField1.setForeground(new java.awt.Color(250, 245, 216));

        addRequestButton.setBackground(new java.awt.Color(28, 59, 87));
        addRequestButton.setFont(new java.awt.Font("Andalus", 1, 16)); // NOI18N
        addRequestButton.setForeground(new java.awt.Color(146, 209, 172));
        addRequestButton.setText("Add Request");
        addRequestButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addRequestButtonActionPerformed(evt);
            }
        });

        DeleteRequestButton.setBackground(new java.awt.Color(28, 59, 87));
        DeleteRequestButton.setFont(new java.awt.Font("Andalus", 1, 16)); // NOI18N
        DeleteRequestButton.setForeground(new java.awt.Color(146, 209, 172));
        DeleteRequestButton.setText("Delete Request");
        DeleteRequestButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteRequestButtonActionPerformed(evt);
            }
        });

        prTable.setBackground(new java.awt.Color(19, 65, 88));
        prTable.setForeground(new java.awt.Color(122, 200, 166));
        prTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "RequstID", "Description", "Date", "Address", "Quantity"
            }
        ));
        jScrollPane1.setViewportView(prTable);

        ViewDetailsButton.setBackground(new java.awt.Color(28, 59, 87));
        ViewDetailsButton.setFont(new java.awt.Font("Andalus", 1, 16)); // NOI18N
        ViewDetailsButton.setForeground(new java.awt.Color(146, 209, 172));
        ViewDetailsButton.setText("View Details");
        ViewDetailsButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewDetailsButtonActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Andalus", 1, 16)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(28, 59, 87));
        jLabel13.setText("Quantity");

        quantityField1.setBackground(new java.awt.Color(19, 65, 88));
        quantityField1.setForeground(new java.awt.Color(250, 245, 216));

        jTable1.setBackground(new java.awt.Color(19, 65, 88));
        jTable1.setForeground(new java.awt.Color(122, 200, 166));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane4.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(quantityField1, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                            .addComponent(addressField1)
                            .addComponent(descriptionField1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(addRequestButton, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ViewDetailsButton))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(DeleteRequestButton, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(62, 62, 62))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 177, Short.MAX_VALUE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(addRequestButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(ViewDetailsButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel12)
                        .addComponent(descriptionField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(addressField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel13)
                            .addComponent(quantityField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(DeleteRequestButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(39, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Requests  ", jPanel2);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(searchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)))
                .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 606, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 122, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(91, Short.MAX_VALUE))
        );

        jPanel13.setBackground(new java.awt.Color(28, 59, 87));

        jPanel14.setMinimumSize(new java.awt.Dimension(124, 50));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jLabel9.setFont(new java.awt.Font("Microsoft Uighur", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(247, 239, 211));
        jLabel9.setText("WELCOME");

        RequestTrackingButton.setBackground(new java.awt.Color(146, 209, 172));
        RequestTrackingButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        RequestTrackingButton.setForeground(new java.awt.Color(28, 59, 87));
        RequestTrackingButton.setText("Request ");
        RequestTrackingButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        RequestTrackingButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RequestTrackingButton.setMaximumSize(new java.awt.Dimension(124, 50));
        RequestTrackingButton.setMinimumSize(new java.awt.Dimension(124, 50));
        RequestTrackingButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RequestTrackingButtonActionPerformed(evt);
            }
        });

        InventoryMGButton.setBackground(new java.awt.Color(146, 209, 172));
        InventoryMGButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        InventoryMGButton.setForeground(new java.awt.Color(28, 59, 87));
        InventoryMGButton.setText(" Inventory");
        InventoryMGButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        InventoryMGButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        InventoryMGButton.setMaximumSize(new java.awt.Dimension(124, 50));
        InventoryMGButton.setMinimumSize(new java.awt.Dimension(124, 50));
        InventoryMGButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InventoryMGButtonActionPerformed(evt);
            }
        });

        SalesPurchaseButton.setBackground(new java.awt.Color(146, 209, 172));
        SalesPurchaseButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        SalesPurchaseButton.setForeground(new java.awt.Color(28, 59, 87));
        SalesPurchaseButton.setText("Sales");
        SalesPurchaseButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SalesPurchaseButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SalesPurchaseButton.setMaximumSize(new java.awt.Dimension(124, 50));
        SalesPurchaseButton.setMinimumSize(new java.awt.Dimension(124, 50));
        SalesPurchaseButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalesPurchaseButtonActionPerformed(evt);
            }
        });

        DashboardPanelButton.setBackground(new java.awt.Color(146, 209, 172));
        DashboardPanelButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        DashboardPanelButton.setForeground(new java.awt.Color(28, 59, 87));
        DashboardPanelButton.setText("Dashboard");
        DashboardPanelButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        DashboardPanelButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DashboardPanelButton.setMaximumSize(new java.awt.Dimension(124, 50));
        DashboardPanelButton.setMinimumSize(new java.awt.Dimension(124, 50));
        DashboardPanelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DashboardPanelButtonActionPerformed(evt);
            }
        });

        SupplierMGButton.setBackground(new java.awt.Color(146, 209, 172));
        SupplierMGButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        SupplierMGButton.setForeground(new java.awt.Color(28, 59, 87));
        SupplierMGButton.setText("Supplier MG");
        SupplierMGButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SupplierMGButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SupplierMGButton.setMaximumSize(new java.awt.Dimension(124, 50));
        SupplierMGButton.setMinimumSize(new java.awt.Dimension(124, 50));
        SupplierMGButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SupplierMGButtonActionPerformed(evt);
            }
        });

        icon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/acont.jpg"))); // NOI18N

        OffLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/inof.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DashboardPanelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(InventoryMGButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SalesPurchaseButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(RequestTrackingButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel13Layout.createSequentialGroup()
                            .addComponent(icon)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(OffLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(SupplierMGButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(170, 170, 170))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(DashboardPanelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(InventoryMGButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(155, 155, 155)
                        .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(SalesPurchaseButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(RequestTrackingButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(SupplierMGButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(icon, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(OffLabel, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(29, 29, 29))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void InventoryMGButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InventoryMGButtonActionPerformed
        // TODO add your handling code here:
           new itemmanagement.ItemManagerForm().setVisible(true);
          dispose();
    }//GEN-LAST:event_InventoryMGButtonActionPerformed
private void loadInventoryIntoRightTable() {
    DefaultTableModel model = new DefaultTableModel();
    model.setColumnIdentifiers(new String[]{"Item Code", "Item Name", "Price", "Supplier ID"});

    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.INVENTORY_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split("\\|");
            if (data.length >= 5) {
                model.addRow(new Object[]{
                    data[0].trim(), // Item Code
                    data[1].trim(), // Item Name
                    data[2].trim(), // Price
                    data[3].trim()  // Supplier ID
                });
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Could not load inventory: " + e.getMessage());
    }

    jTable1.setModel(model);
}
    private void DashboardPanelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DashboardPanelButtonActionPerformed
        // TODO add your handling code here:
              DashboardPanel dashboard = new DashboardPanel();
            dashboard.setVisible(true);
            dispose();
    }//GEN-LAST:event_DashboardPanelButtonActionPerformed

    private void SalesPurchaseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalesPurchaseButtonActionPerformed
        // TODO add your handling code here:
          new salesmanagement.SalesPurchaseForm().setVisible(true);
          dispose();
    }//GEN-LAST:event_SalesPurchaseButtonActionPerformed

    private void SupplierMGButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SupplierMGButtonActionPerformed
        // TODO add your handling code here:
          new SupplierManagementForm().setVisible(true);
           dispose();
    }//GEN-LAST:event_SupplierMGButtonActionPerformed

    /*Abstraction*/
    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
        // TODO add your handling code here:
           String keyword = searchField.getText().trim().toLowerCase();

    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
    jTable1.setRowSorter(sorter);

    if (keyword.isEmpty()) {
        sorter.setRowFilter(null); 
    } else {
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword, 1)); 
    }

    }//GEN-LAST:event_searchButtonActionPerformed

    private void DeleteRequestButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteRequestButtonActionPerformed
     int selectedRow = prTable.getSelectedRow();

if (selectedRow == -1) {
    JOptionPane.showMessageDialog(this, "Please select a row to delete.");
    return;
}

DefaultTableModel model = (DefaultTableModel) prTable.getModel();
String requestID = model.getValueAt(selectedRow, 0).toString(); 
model.removeRow(selectedRow); 

String inputFile = SharedPaths.PR_FILE;
String tempFile = "temp_prdata.txt";

try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
     PrintWriter pw = new PrintWriter(new FileWriter(tempFile))) {

    String line;
    while ((line = br.readLine()) != null) {
        String[] parts = line.split("\\|");
        if (parts.length > 0 && !parts[0].equals(requestID)) {
            pw.println(line);
        }
    }

} catch (IOException e) {
    JOptionPane.showMessageDialog(this, " Error deleting request: " + e.getMessage());
    return;
}

File oldFile = new File(inputFile);
File newFile = new File(tempFile);

if (oldFile.delete()) {
    if (!newFile.renameTo(oldFile)) {
        JOptionPane.showMessageDialog(this, "Could not rename temp file.");
    }
} else {
    JOptionPane.showMessageDialog(this, "Could not delete original file.");
}

JOptionPane.showMessageDialog(this, "Request deleted successfully!");
    }//GEN-LAST:event_DeleteRequestButtonActionPerformed

    private void addRequestButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addRequestButtonActionPerformed
    String description = descriptionField1.getText().trim();
    String address = addressField1.getText().trim();  
    String quantityStr = quantityField1.getText().trim();

    if (description.isEmpty() || address.isEmpty() || quantityStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, " Please fill in all fields.");
        return;
    }

    int quantity;
    try {
        quantity = (int) Double.parseDouble(quantityStr); 
        if (quantity <= 0) throw new NumberFormatException();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Quantity must be a positive integer.");
        return;
    }

    String todayDate = java.time.LocalDate.now().toString();
    String matchedItemID = "ITM000";
    double unitPrice = 0.0;
    boolean itemFound = false;

    // 🔎 Find Item ID & unit price
    List<String> updatedInventoryLines = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.INVENTORY_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split("\\|");
            if (data.length >= 2 && data[1].trim().equalsIgnoreCase(description)) {
                matchedItemID = data[0].trim();
                unitPrice = Double.parseDouble(data[2].trim());
                itemFound = true;
            }
            updatedInventoryLines.add(line);
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error reading inventory.");
        return;
    }

    if (!itemFound) {
        JOptionPane.showMessageDialog(this, "Item not found in inventory.");
        return;
    }

    double totalPrice = unitPrice * quantity;
    String requestID = generateNextPRID();
    Usershared currentUser = SessionUser.getCurrentUser();
    String salesManagerID = currentUser != null ? currentUser.getUserID() : "SM000";

    String supplierID = "SUP000";
    String supplierEmail = "email@x.com";
    boolean supplierFound = false;

   
    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.SUPPLIER_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 3 && parts[2].trim().equalsIgnoreCase(address)) {
                supplierID = parts[0].trim();
                supplierEmail = parts[4].trim();
                supplierFound = true;
                break;
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error reading supplier file.");
        return;
    }

    // 🆕 Add new supplier if not found
    boolean supplierAdded = false;
    if (!supplierFound) {
        supplierID = generateNextSupplierID();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SharedPaths.SUPPLIER_FILE, true))) {
            bw.write(supplierID + " | Unknown | " + address + " | Unknown | " + supplierEmail + " | Unknown");
            bw.newLine();
            supplierAdded = true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save new supplier.");
            return;
        }

        
        List<String> finalInventoryLines = new ArrayList<>();
        for (String invLine : updatedInventoryLines) {
            String[] parts = invLine.split("\\|");
            if (parts.length >= 2 && parts[1].trim().equalsIgnoreCase(description)) {
             
                if (parts.length >= 6) {
                    parts[3] = supplierID;
                    parts[4] = address;
                } else {
                    while (parts.length < 6) {
                        invLine += "|";
                    }
                    invLine = parts[0] + "|" + parts[1] + "|" + parts[2] + "|" + supplierID + "|" + address + "|No";
                }
                finalInventoryLines.add(String.join("|", parts));
            } else {
                finalInventoryLines.add(invLine);
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SharedPaths.INVENTORY_FILE))) {
            for (String line : finalInventoryLines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to update inventory.");
        }
    }

   
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(SharedPaths.PR_FILE, true))) {
        bw.write(requestID + "|" + salesManagerID + "|" + matchedItemID + "|" + description + "|" + quantity +
                 "|" + todayDate + "|" + supplierID + "|" + address + "|" + supplierEmail + "|" + todayDate + "|Pending");
        bw.newLine();

       
        DefaultTableModel model = (DefaultTableModel) prTable.getModel();
        model.addRow(new Object[]{requestID, description, todayDate, address, quantity});

        
        descriptionField1.setText("");
        addressField1.setText("");
        quantityField1.setText("");

        String message = " Request added!\nTotal Price: RM " + String.format("%.2f", totalPrice);
        if (supplierAdded) {
            message += "\n\n📌 New supplier added!\nPlease visit *Supplier Management* to complete their details.";
        }
        JOptionPane.showMessageDialog(this, message);
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Failed to save request: " + e.getMessage());
    }
    }//GEN-LAST:event_addRequestButtonActionPerformed
private String generateNextPRID() {
    int maxID = 0;
    String path = SharedPaths.PR_FILE;

    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split("\\|");
            if (data.length >= 1 && data[0].startsWith("PR")) {
                int id = Integer.parseInt(data[0].substring(2));
                if (id > maxID) {
                    maxID = id;
                }
            }
        }
    } catch (IOException | NumberFormatException ignored) {}

    return "PR" + String.format("%03d", maxID + 1);
}
private String generateNextSupplierID() {
    int maxID = 0;
    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.SUPPLIER_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 1 && parts[0].trim().startsWith("SUP")) {
                try {
                    int id = Integer.parseInt(parts[0].trim().substring(3));
                    if (id > maxID) maxID = id;
                } catch (NumberFormatException ignored) {}
            }
        }
    } catch (IOException ignored) {}
    return "SUP" + String.format("%03d", maxID + 1);
}
//private void viewRequisitionDetails(String requestID) {
//    String path = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\prdata.txt";
//    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
//        String line;
//        while ((line = br.readLine()) != null) {
//            String[] data = line.split("\\|");
//            if (data.length >= 11 && data[0].equals(requestID)) {
//                StringBuilder sb = new StringBuilder();
//                sb.append("PR ID: ").append(data[0]).append("\n");
//                sb.append("Sales Manager: ").append(data[1]).append("\n");
//                sb.append("Item Code: ").append(data[2]).append("\n");
//                sb.append("Item Name: ").append(data[3]).append("\n");
//                sb.append("Quantity: ").append(data[4]).append("\n");
//                sb.append("Delivery Date: ").append(data[5]).append("\n");
//                sb.append("Supplier Code: ").append(data[6]).append("\n");
//                sb.append("Supplier Name: ").append(data[7]).append("\n");
//                sb.append("Email: ").append(data[8]).append("\n");
//                sb.append("Request Date: ").append(data[9]).append("\n");
//                sb.append("Status: ").append(data[10]);
//
//                requisitionDetailsTextArea.setText(sb.toString());
//                jTabbedPane1.setSelectedIndex(2); // Switch to Requisition View tab
//                return;
//            }
//        }
//    } catch (IOException e) {
//        JOptionPane.showMessageDialog(this, "❌ Error loading requisition: " + e.getMessage());
//    }
//}
    private void ViewDetailsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewDetailsButtonActionPerformed
  int selectedRow = prTable.getSelectedRow();

if (selectedRow == -1) {
    JOptionPane.showMessageDialog(this, "❗ Please select a request to view.");
    return;
}

DefaultTableModel model = (DefaultTableModel) prTable.getModel();
String selectedPRID = model.getValueAt(selectedRow, 0).toString(); // PR ID

String filePath = SharedPaths.PR_FILE;

try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
    String line;
    while ((line = br.readLine()) != null) {
        String[] data = line.split("\\|");
        if (data.length >= 11 && data[0].equals(selectedPRID)) {
            StringBuilder details = new StringBuilder();
            details.append("PR ID: ").append(data[0]).append("\n");
            details.append("Sales Manager ID: ").append(data[1]).append("\n");
            details.append("Item Code: ").append(data[2]).append("\n");
            details.append("Item Name: ").append(data[3]).append("\n");
            details.append("Quantity: ").append(data[4]).append("\n");
            details.append("Required Delivery Date: ").append(data[5]).append("\n");
            details.append("Supplier Code: ").append(data[6]).append("\n");
            details.append("Supplier Name: ").append(data[7]).append("\n");
            details.append("Supplier Email: ").append(data[8]).append("\n");
            details.append("Requisition Date: ").append(data[9]).append("\n");
            details.append("Status: ").append(data[10]);

            requisitionDetailsTextArea.setText(details.toString());

            // Auto switch to "Requisition View" tab (index 2)
            jTabbedPane1.setSelectedIndex(2);
            return;
        }
    }
    JOptionPane.showMessageDialog(this, "No matching record found in file.");
} catch (IOException e) {
    JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
}
    }//GEN-LAST:event_ViewDetailsButtonActionPerformed

    private void RequestTrackingButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RequestTrackingButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RequestTrackingButtonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
      String targetID = jTextField1.getText().trim();
String updatedLine = targetID + "|" + jTextField2.getText().trim() + "|" +
                     jTextField3.getText().trim() + "|" + comboitem.getSelectedItem().toString() + "|" +
                     jTextField5.getText().trim() + "|" + jTextField11.getText().trim() + "|" +
                     jTextField6.getText().trim() + "|" + suppliercombo.getSelectedItem().toString() + "|" +
                     jTextField8.getText().trim() + "|" + jTextField9.getText().trim() + "|" +
                     jTextField10.getText().trim();

String inputPath = SharedPaths.PR_FILE;
File inputFile = new File(inputPath);
File tempFile = new File("temp_prdata.txt");

try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
     BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

    String currentLine;
    while ((currentLine = reader.readLine()) != null) {
        String[] parts = currentLine.split("\\|");
        if (parts.length >= 1 && parts[0].equals(targetID)) {
            writer.write(updatedLine);
        } else {
            writer.write(currentLine);
        }
        writer.newLine();
    }
} catch (IOException e) {
    e.printStackTrace();
}

if (inputFile.delete() && tempFile.renameTo(inputFile)) {
    JOptionPane.showMessageDialog(this, "Requisition updated!");
    loadRequestsFromFile(); // Refresh tables
} else {
    JOptionPane.showMessageDialog(this, "Update failed.");
}
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField9ActionPerformed
private void loadRequestsFromFile() {
    DefaultTableModel model = (DefaultTableModel) prTable.getModel();
    model.setRowCount(0); // Clear existing rows

    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.PR_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split("\\|");
            if (data.length >= 11) {
                String requestID = data[0];
                String itemName = data[3];
                String deliveryDate = data[5];
                String supplierName = data[7];
                String quantity = data[4];

                model.addRow(new Object[]{requestID, itemName, deliveryDate, supplierName, quantity});
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Could not load data: " + e.getMessage());
    }
}

private void loadComboBoxData() {
    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.INVENTORY_FILE))) {
        String line;
        comboitem.removeAllItems();
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 2) {
                comboitem.addItem(parts[1].trim()); // Item Name
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Failed to load items: " + e.getMessage());
    }

    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.SUPPLIER_FILE))) {
        String line;
        suppliercombo.removeAllItems();
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 3) {
                suppliercombo.addItem(parts[2].trim()); // Supplier Name
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Failed to load suppliers: " + e.getMessage());
    }
}
private void loadPurchaseOrdersFromPRData() {
    DefaultTableModel model = (DefaultTableModel) purchaseOrdersTable.getModel();
    model.setRowCount(0); // Clear existing rows

    try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.PO_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 12) {
                String requestID = parts[1];         
                String itemCode = parts[2];          
                String quantity = parts[3];
                String neededDate = parts[6];        
                String supplierName = parts[5];      
                String email = "N/A";                
                String status = parts[10];           

                model.addRow(new Object[]{requestID, itemCode, quantity, neededDate, supplierName, email, status});
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error loading purchase orders: " + e.getMessage());
    }
}    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(RequestTrackingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RequestTrackingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RequestTrackingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RequestTrackingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RequestTrackingForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton DashboardPanelButton;
    private javax.swing.JButton DeleteRequestButton;
    private javax.swing.JLabel ExitLabel;
    private javax.swing.JButton InventoryMGButton;
    private javax.swing.JLabel OffLabel;
    private javax.swing.JButton RequestTrackingButton;
    private javax.swing.JButton SalesPurchaseButton;
    private javax.swing.JButton SupplierMGButton;
    private javax.swing.JButton ViewDetailsButton;
    private javax.swing.JButton addRequestButton;
    private javax.swing.JTextField addressField1;
    private javax.swing.JComboBox<String> comboitem;
    private javax.swing.JTextField descriptionField1;
    private javax.swing.JLabel icon;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    private javax.swing.JTable prTable;
    private javax.swing.JTable purchaseOrdersTable;
    private javax.swing.JTextField quantityField1;
    private javax.swing.JTextArea requisitionDetailsTextArea;
    private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchField;
    private javax.swing.JComboBox<String> suppliercombo;
    // End of variables declaration//GEN-END:variables
}
