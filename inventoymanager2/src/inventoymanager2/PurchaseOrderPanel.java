//package inventoymanager2;
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.io.*;
//import java.util.ArrayList;
//
//public class PurchaseOrderPanel extends JPanel {
//
//    private JTable purchaseHistoryTable;
//    private DefaultTableModel model;
//    private ArrayList<I_PurchaseOrder> orders = new ArrayList<>();
//    private ImMain mainFrame;
//
//    public PurchaseOrderPanel(ImMain frame) {
//        this.mainFrame = frame;
//        setBackground(new Color(250, 241, 214));
//        setLayout(new BorderLayout(20, 20));
//
//        // Table setup
//        model = new DefaultTableModel(new String[]{"PO ID", "Supplier Name", "Order Date", "Total Amount"}, 0);
//        purchaseHistoryTable = new JTable(model);
//        JScrollPane scrollPane = new JScrollPane(purchaseHistoryTable);
//        add(scrollPane, BorderLayout.CENTER);
//
//        // Bottom buttons
//        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
//        JButton viewPOHistoryBtn = new JButton("PO History");
//        JButton verifyBtn = new JButton("Verify");
//        verifyBtn.addActionListener(e -> verifySelectedPurchaseOrder());
//        bottomPanel.add(viewPOHistoryBtn);
//        bottomPanel.add(verifyBtn);
//        add(bottomPanel, BorderLayout.SOUTH);
//
//        // Load and display purchase history
//        loadPurchaseHistory();
//
//        // Table row selection listener
//        purchaseHistoryTable.getSelectionModel().addListSelectionListener(e -> {
//            if (!e.getValueIsAdjusting()) {
//                int index = purchaseHistoryTable.getSelectedRow();
//                if (index >= 0 && index < orders.size()) {
//                    I_PurchaseOrder selectedPO = orders.get(index);
//                    PurchaseOrders poPanel = new PurchaseOrders();
//                    poPanel.displayPO(selectedPO);
//                    mainFrame.setMainPanelContent(poPanel);
//                }
//            }
//        });
//    }
//
//  private void verifySelectedPurchaseOrder() {
//    int selectedRow = purchaseHistoryTable.getSelectedRow();
//
//    if (selectedRow < 0 || selectedRow >= orders.size()) {
//        JOptionPane.showMessageDialog(this, "Please select a purchase order to verify.");
//        return;
//    }
//
//    I_PurchaseOrder selectedPO = orders.get(selectedRow);
//
//    // ✅ Confirm both approvals
//    if (!"Approved".equalsIgnoreCase(selectedPO.pmStatus) || !"Approved".equalsIgnoreCase(selectedPO.fmStatus)) {
//        JOptionPane.showMessageDialog(this, "Only fully approved POs (PM and FM) can be verified.");
//        return;
//    }
//
//    // ✅ Prepare PO model
//    DefaultTableModel poModel = new DefaultTableModel();
//    poModel.setColumnIdentifiers(new String[]{
//        "PO ID", "PR ID", "Item ID", "Quantity", "Supplier Code", "Supplier Name",
//        "Delivery Date", "Order Date", "PM Status", "FM Status", "Payment Status", "Total"
//    });
//
//    poModel.addRow(new Object[]{
//        selectedPO.poId, selectedPO.prId, selectedPO.itemId, selectedPO.quantity,
//        selectedPO.supplierCode, selectedPO.supplierName,
//        selectedPO.deliveryDate, selectedPO.orderDate,
//        selectedPO.pmStatus, selectedPO.fmStatus,
//        selectedPO.paymentStatus, selectedPO.total
//    });
//
//    // ✅ Load real inventory from inventory.txt
//    DefaultTableModel stockModel = new DefaultTableModel(new String[]{"Item Code", "Item Name", "Quantity"}, 0);
//    try (BufferedReader reader = new BufferedReader(new FileReader(sharing_utilities.SharedPaths.INVENTORY_FILE))) {
//        String line;
//        while ((line = reader.readLine()) != null) {
//            String[] parts = line.split("\\|");
//            if (parts.length >= 3) {
//                stockModel.addRow(new Object[]{parts[0].trim(), parts[1].trim(), parts[2].trim()});
//            }
//        }
//    } catch (IOException e) {
//        JOptionPane.showMessageDialog(this, "Failed to load inventory for verification: " + e.getMessage());
//        return;
//    }
//
//    // ✅ Call the verifier logic
//    PurchaseOrderVerifier.verifyPurchaseOrders(poModel, stockModel);
//}
//
//   private void loadPurchaseHistory() {
//    model.setRowCount(0); // Clear table
//    orders.clear();       // Clear previous records
//
//    try (BufferedReader br = new BufferedReader(new FileReader(sharing_utilities.SharedPaths.PO_FILE))) {
//        String line;
//        while ((line = br.readLine()) != null) {
//            String[] parts = line.split("\\|");
//            if (parts.length < 12) continue; // Skip malformed lines
//
//            for (int i = 0; i < parts.length; i++) {
//                parts[i] = parts[i].trim();
//            }
//
//            String pmStatus = parts[8];
//            String fmStatus = parts[9];
//
//            if (pmStatus.equalsIgnoreCase("Approved") && fmStatus.equalsIgnoreCase("Approved")) {
//                I_PurchaseOrder po = new I_PurchaseOrder(parts);
//                orders.add(po);
//                model.addRow(new Object[]{po.poId, po.supplierName, po.orderDate, po.total});
//            }
//        }
//    } catch (IOException e) {
//        JOptionPane.showMessageDialog(this, "Error reading purchase history: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//    }
//}
//}


package inventoymanager2;

import FileHandler.InventoryFileService;
import model.PurchaseOrder;
import model.InventoryItem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PurchaseOrderPanel extends JPanel {

    private JTable purchaseHistoryTable;
    private DefaultTableModel model;
    private List<PurchaseOrder> orders = new ArrayList<>();
    private ImMain mainFrame;

    public PurchaseOrderPanel(ImMain frame) {
          this.mainFrame = frame;
    setLayout(new BorderLayout(20, 20));
    setBackground(new Color(250, 241, 214));

    model = new DefaultTableModel(new String[]{"PO ID", "Supplier Name", "Order Date", "Total Amount"}, 0);
    purchaseHistoryTable = new JTable(model);


    purchaseHistoryTable.setBackground(new Color(19, 65, 88));         
    purchaseHistoryTable.setForeground(new Color(122, 200, 166));        
    purchaseHistoryTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));  
    purchaseHistoryTable.setRowHeight(20);                              

  
    JScrollPane scrollPane = new JScrollPane(purchaseHistoryTable);
    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    add(scrollPane, BorderLayout.CENTER);

 
    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

    add(bottomPanel, BorderLayout.SOUTH);

    loadPurchaseHistory();

        purchaseHistoryTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int index = purchaseHistoryTable.getSelectedRow();
                if (index >= 0 && index < orders.size()) {
                    PurchaseOrder selected = orders.get(index);
                    PurchaseOrders detailsPanel = new PurchaseOrders();
                    detailsPanel.displayPO(selected);
                    mainFrame.setMainPanelContent(detailsPanel);
                }
            }
        });
    }

    private void loadPurchaseHistory() {
        model.setRowCount(0);
        orders.clear();

        for (PurchaseOrder po : InventoryFileService.loadPurchaseOrders()) {
            if (po.getPmStatus().equalsIgnoreCase("Approved") &&
                po.getFmStatus().equalsIgnoreCase("Approved")) {

                orders.add(po);
                model.addRow(new Object[]{
                    po.getPoID(), po.getSupplierName(), po.getOrderDate(), po.getTotalPrice()
                });
            }
        }
    }

    private void verifySelectedPO() {
        int row = purchaseHistoryTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a purchase order to verify.");
            return;
        }

        PurchaseOrder selectedPO = orders.get(row);

        if (!"Approved".equalsIgnoreCase(selectedPO.getPmStatus()) ||
            !"Approved".equalsIgnoreCase(selectedPO.getFmStatus())) {
            JOptionPane.showMessageDialog(this, "Only fully approved POs can be verified.");
            return;
        }

        DefaultTableModel poModel = new DefaultTableModel();
        poModel.setColumnIdentifiers(new String[]{
            "PO ID", "PR ID", "Item ID", "Quantity", "Supplier Code", "Supplier Name",
            "Delivery Date", "Order Date", "PM Status", "FM Status", "Payment Status", "Total"
        });

        poModel.addRow(new Object[]{
            selectedPO.getPoID(), selectedPO.getPrID(), selectedPO.getItemID(),
            selectedPO.getQuantity(), selectedPO.getSupplierID(), selectedPO.getSupplierName(),
            selectedPO.getDeliveryDate(), selectedPO.getOrderDate(),
            selectedPO.getPmStatus(), selectedPO.getFmStatus(),
            selectedPO.getPaymentStatus(), selectedPO.getTotalPrice()
        });

        DefaultTableModel inventoryModel = new DefaultTableModel(new String[]{
            "Item Code", "Item Name", "Quantity"
        }, 0);

        for (InventoryItem item : InventoryFileService.loadInventory()) {
            inventoryModel.addRow(new Object[]{
                item.getItemCode(), item.getItemName(), item.getQuantity()
            });
        }

        PurchaseOrderVerifier.verifyPurchaseOrders(poModel, inventoryModel);
    }

    private void openSelectedPO() {
        int index = purchaseHistoryTable.getSelectedRow();
        if (index >= 0 && index < orders.size()) {
            PurchaseOrders poPanel = new PurchaseOrders();
            poPanel.displayPO(orders.get(index));
            mainFrame.setMainPanelContent(poPanel);
        }
    }
}
