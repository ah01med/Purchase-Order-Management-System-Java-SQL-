
package inventoymanager2;

import FileHandler.InventoryFileService;
import model.InventoryItem;
import sharing_utilities.SharedPaths;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class LowStockManage {

    public static void checkAndHighlightLowStock(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        StringBuilder lowStockData = new StringBuilder();

        table.setDefaultRenderer(Object.class, new TableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                JLabel label = new JLabel(value != null ? value.toString() : "");
                try {
                    int quantity = Integer.parseInt(table.getValueAt(row, 2).toString());
                    int threshold = Integer.parseInt(table.getValueAt(row, 7).toString());
                    if (quantity < threshold) {
                        label.setOpaque(true);
                        label.setBackground(Color.RED);
                        label.setForeground(Color.WHITE);
                    }
                } catch (Exception ignored) {}
                return label;
            }
        });

       
        for (int i = 0; i < model.getRowCount(); i++) {
            try {
                int quantity = Integer.parseInt(model.getValueAt(i, 2).toString());
                int threshold = Integer.parseInt(model.getValueAt(i, 7).toString());
                if (quantity < threshold) {
                    for (int j = 0; j < model.getColumnCount(); j++) {
                        lowStockData.append(model.getValueAt(i, j));
                        if (j < model.getColumnCount() - 1) lowStockData.append(" | ");
                    }
                    lowStockData.append("\n");
                }
            } catch (Exception ignored) {}
        }

        // Save to Low_Stock.txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SharedPaths.LOW_STOCK_FILE))) {
            writer.write(lowStockData.toString());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error writing low stock data: " + e.getMessage());
        }

        table.repaint();
    }

    public static void displayLowStockInTable(JTable table) {
        String[] columns = {
            "Item Code", "Item Name", "Quantity", "Supplier Code", "Supplier Name",
            "Supplier Email", "Last Updated", "Min Threshold", "Status", "PO Updated"
        };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table.setModel(model);

        List<InventoryItem> items = InventoryFileService.loadInventory();
        for (InventoryItem item : items) {
            if (item.getQuantity() < item.getMinThreshold()) {
                model.addRow(new Object[]{
                    item.getItemCode(), item.getItemName(), item.getQuantity(),
                    item.getSupplierCode(), item.getSupplierName(), item.getSupplierEmail(),
                    item.getLastUpdated(), item.getMinThreshold(), item.getStatus(), item.getPoUpdated()
                });
            }
        }
    }
}
