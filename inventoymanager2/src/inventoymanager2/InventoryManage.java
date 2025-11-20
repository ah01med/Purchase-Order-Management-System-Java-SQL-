package inventoymanager2;

import model.InventoryItem;
import FileHandler.InventoryFileService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class InventoryManage {

    public static void loadInventory(DefaultTableModel model) {
        model.setRowCount(0);
        List<InventoryItem> items = InventoryFileService.loadInventory();
        for (InventoryItem item : items) {
            model.addRow(new Object[]{
                item.getItemCode(), item.getItemName(), item.getQuantity(),
                item.getSupplierCode(), item.getSupplierName(), item.getSupplierEmail(),
                item.getLastUpdated(), item.getMinThreshold(), item.getStatus(),
                item.getPoUpdated()
            });
        }
    }

    public static void saveInventory(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        List<InventoryItem> items = new ArrayList<>();
        for (int i = 0; i < model.getRowCount(); i++) {
            try {
                items.add(new InventoryItem(
                    model.getValueAt(i, 0).toString(),
                    model.getValueAt(i, 1).toString(),
                    Integer.parseInt(model.getValueAt(i, 2).toString()),
                    model.getValueAt(i, 3).toString(),
                    model.getValueAt(i, 4).toString(),
                    model.getValueAt(i, 5).toString(),
                    model.getValueAt(i, 6).toString(),
                    Integer.parseInt(model.getValueAt(i, 7).toString()),
                    model.getValueAt(i, 8).toString(),
                    model.getValueAt(i, 9).toString()
                ));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error saving row " + i + ": " + e.getMessage());
            }
        }
        InventoryFileService.saveInventory(items);
    }

    public static void deleteInventoryRow(JTable table, int selectedRow) {
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Please select a row to delete.");
            return;
        }
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.removeRow(selectedRow);
        saveInventory(table);
    }

    public static void updateInventory(DefaultTableModel model, int selectedRow,
                                       String itemCode, String itemName, String quantity,
                                       String supplierCode, String supplierName, String supplierEmail,
                                       String lastUpdated, String threshold, String status) throws IOException {
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(null, "Please select a row to update.");
            return;
        }

        model.setValueAt(itemCode, selectedRow, 0);
        model.setValueAt(itemName, selectedRow, 1);
        model.setValueAt(quantity, selectedRow, 2);
        model.setValueAt(supplierCode, selectedRow, 3);
        model.setValueAt(supplierName, selectedRow, 4);
        model.setValueAt(supplierEmail, selectedRow, 5);
        model.setValueAt(lastUpdated, selectedRow, 6);
        model.setValueAt(threshold, selectedRow, 7);
        model.setValueAt(status, selectedRow, 8);

        if (model.getColumnCount() >= 10) {
            model.setValueAt("No", selectedRow, 9);
        }

        saveInventory(new JTable(model));
        JOptionPane.showMessageDialog(null, "Inventory updated successfully.");
    }

    public static void addInventory(DefaultTableModel model, JTable table,
                                    String itemCode, String itemName, String quantity,
                                    String supplierCode, String supplierName, String supplierEmail,
                                    String lastUpdated, String threshold, String status) {
        if (itemCode.isEmpty() || itemName.isEmpty() || quantity.isEmpty() || supplierCode.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all required fields.");
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equals(itemCode)) {
                JOptionPane.showMessageDialog(null, "Item code must be unique.");
                return;
            }
        }

        try {
            int qty = Integer.parseInt(quantity);
            int thresh = Integer.parseInt(threshold);
            if (qty < 0 || thresh < 0) throw new NumberFormatException();

            model.addRow(new Object[]{
                itemCode, itemName, qty, supplierCode, supplierName,
                supplierEmail, lastUpdated, thresh, status, "No"
            });

            saveInventory(table);
            JOptionPane.showMessageDialog(null, "Item added successfully.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Quantity and Threshold must be positive numbers.");
        }
    }
}


