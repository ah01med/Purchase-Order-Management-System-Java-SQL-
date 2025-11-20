package inventoymanager2;

import FileHandler.InventoryFileService;
import model.InventoryItem;
import model.PurchaseOrder;
import model.PurchaseRequisition;
import model.Supplier;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.*;

public class InventoryStockUpdater {

    public static void applyApprovedPOsToInventory(JTable inventoryTable, JTable approvePOs) {
        DefaultTableModel inventoryModel = (DefaultTableModel) inventoryTable.getModel();
        DefaultTableModel poModel = (DefaultTableModel) approvePOs.getModel();

        Set<String> processedPOs = new HashSet<>(InventoryFileService.loadUpdatedPOIDs());
        List<String> newProcessedPOs = new ArrayList<>();
        List<String> missingItems = new ArrayList<>();
        boolean inventoryChanged = false;

        List<InventoryItem> currentInventory = InventoryFileService.loadInventory();
        Map<String, InventoryItem> inventoryMap = new LinkedHashMap<>();
        for (InventoryItem item : currentInventory) {
            inventoryMap.put(item.getItemCode(), item);
        }

        for (int i = 0; i < poModel.getRowCount(); i++) {
            String poID = poModel.getValueAt(i, 0).toString().trim();
            String itemID = poModel.getValueAt(i, 1).toString().trim();
            int qty = Integer.parseInt(poModel.getValueAt(i, 2).toString().trim());
            String orderDate = poModel.getValueAt(i, 3).toString().trim();

            if (processedPOs.contains(poID)) continue;

            InventoryItem item = inventoryMap.get(itemID);
            if (item != null) {
                int updatedQty = item.getQuantity() + qty;
                item.setQuantity(updatedQty);
                item.setPoUpdated("Yes");
                inventoryChanged = true;
            } else {
                PurchaseOrder matchedPO = InventoryFileService.loadPurchaseOrders().stream()
                        .filter(po -> po.getPoID().equals(poID))
                        .findFirst().orElse(null);

                if (matchedPO != null) {
                  
                    String itemName = "New Item";
                    for (PurchaseRequisition pr : InventoryFileService.loadRequisitions()) {
                        if (pr.getItemID().equalsIgnoreCase(itemID)) {
                            itemName = pr.getItemName(); 
                            break;
                        }
                    }

                
                    String supplierEmail = getSupplierEmailByID(matchedPO.getSupplierID());

                    InventoryItem newItem = new InventoryItem(
                            itemID,
                            itemName,
                            qty,
                            matchedPO.getSupplierID(),
                            matchedPO.getSupplierName(),
                            supplierEmail,
                            orderDate,
                            10,
                            "OK",
                            "Yes"
                    );
                    inventoryMap.put(itemID, newItem);
                    inventoryChanged = true;
                } else {
                    missingItems.add(itemID);
                }
            }

            newProcessedPOs.add(poID);
        }

        // Save updated inventory
        if (inventoryChanged) {
            InventoryFileService.saveInventory(new ArrayList<>(inventoryMap.values()));
            InventoryFileService.saveUpdatedPOIDs(newProcessedPOs);
            JOptionPane.showMessageDialog(null, " Inventory successfully updated from approved POs.");
        } else {
            JOptionPane.showMessageDialog(null, "No new POs to apply or inventory already updated.");
        }

        // Reload UI table 
        inventoryModel.setRowCount(0);
        for (InventoryItem item : inventoryMap.values()) {
            inventoryModel.addRow(new Object[]{
                    item.getItemCode(), item.getItemName(), item.getQuantity(),
                    item.getSupplierCode(), item.getSupplierName(), item.getSupplierEmail(),
                    item.getLastUpdated(), item.getMinThreshold(), item.getStatus(), item.getPoUpdated()
            });
        }

        if (!missingItems.isEmpty()) {
            JOptionPane.showMessageDialog(null, " Missing PO details for: " + String.join(", ", missingItems));
        }
    }

    
    private static String getSupplierEmailByID(String supplierID) {
        for (Supplier s : InventoryFileService.loadSuppliers()) {
            if (s.getSupplierID().equalsIgnoreCase(supplierID)) {
                return s.getEmail();
            }
        }
        return "unknown@supplier.com";
    }
}
