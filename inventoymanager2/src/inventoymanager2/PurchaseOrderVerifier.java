package inventoymanager2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PurchaseOrderVerifier {

    public static void verifyPurchaseOrders(DefaultTableModel poModel, DefaultTableModel stockModel) {
        if (poModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "No purchase orders to verify.");
            return;
        }

        if (stockModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "No inventory data available to verify against.");
            return;
        }

     
        for (int i = 0; i < poModel.getRowCount(); i++) {
            try {
                String itemId = poModel.getValueAt(i, 2).toString().trim(); 

                
                double poQtyDouble = Double.parseDouble(poModel.getValueAt(i, 3).toString().trim());
                int poQty = (int) Math.round(poQtyDouble);

                double total = Double.parseDouble(poModel.getValueAt(i, 11).toString().trim()); 

                boolean found = false;

                for (int j = 0; j < stockModel.getRowCount(); j++) {
                    String stockItemId = stockModel.getValueAt(j, 0).toString().trim(); // Item Code

                  
                    double stockQtyDouble = Double.parseDouble(stockModel.getValueAt(j, 2).toString().trim());
                    int stockQty = (int) Math.round(stockQtyDouble);

                    if (itemId.equals(stockItemId)) {
                        found = true;

                        if (poQty <= stockQty) {
                            JOptionPane.showMessageDialog(null,
                                "PO " + poModel.getValueAt(i, 0) + ": ✅ Sufficient stock for Item ID: " + itemId);
                        } else {
                            JOptionPane.showMessageDialog(null,
                                "PO " + poModel.getValueAt(i, 0) + ": ❌ Insufficient stock for Item ID: " + itemId);
                        }
                        break;
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(null,
                        "PO " + poModel.getValueAt(i, 0) + ": ⚠️ Item ID " + itemId + " not found in inventory.");
                }

            } catch (NumberFormatException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "❗ Error: Invalid number format in PO data.\n" + ex.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "❗ Error verifying PO: " + e.getMessage());
            }
        }
    }
}
