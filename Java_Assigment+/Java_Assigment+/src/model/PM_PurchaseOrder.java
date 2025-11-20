package model;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java_assigment.SignaturePanel;
import sharing_utilities.SessionUser;
import utils.ManagePMTextFiles;

public class PM_PurchaseOrder {
    private String poID;
    private String prID;
    private String itemID;
    private int quantity;
    private String supplierID;
    private String approvedBy;
    private String status;
    private LocalDate orderDate;

    public PM_PurchaseOrder() {}

    public PM_PurchaseOrder(String poID, String prID, String itemID, int quantity, String supplierID, String approvedBy, String status, LocalDate orderDate) {
        this.poID = poID;
        this.prID = prID;
        this.itemID = itemID;
        this.quantity = quantity;
        this.supplierID = supplierID;
        this.approvedBy = approvedBy;
        this.status = status;
        this.orderDate = orderDate;
    }

    public static boolean isSignatureEmpty(SignaturePanel panel) {
        return panel.isEmpty();
    }

    public static void addPurchaseOrder(String reqID, String itemID, String qtyStr, String supplierID, SignaturePanel panel) {
        if (reqID.isEmpty() || itemID.isEmpty() || qtyStr.isEmpty() || supplierID.isEmpty() || isSignatureEmpty(panel)) {
            JOptionPane.showMessageDialog(null, "All fields and signature must be filled!");
            return;
        }

        try {
            int qty = Integer.parseInt(qtyStr.trim());
            double unitPrice = getPriceForItem(itemID);
            double total = unitPrice * qty;

            File file = ManagePMTextFiles.getPoFile();
            int lastID = 0;

            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        String[] parts = line.split("\\|");
                        if (parts[0].startsWith("PO")) {
                            int id = Integer.parseInt(parts[0].substring(2));
                            if (id > lastID) lastID = id;
                        }
                    }
                }
                reader.close();
            }

            String newPOID = String.format("PO%03d", lastID + 1);
            LocalDate today = LocalDate.now();
            String username = SessionUser.getUsername();

            String newLine = newPOID + "|" + reqID + "|" + itemID + "|" + qty + "|" + supplierID + "|" + username + "|" + today + "|" + today + "|Approved|Pending|Unpaid|" + String.format("%.2f", total);

            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
            writer.write(newLine);
            writer.newLine();
            writer.close();

            updatePRStatusToApproved(reqID);
            JOptionPane.showMessageDialog(null, "Purchase Order created & PR approved.");
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Quantity must be a number.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error creating PO: " + e.getMessage());
        }
    }

    public static double getPriceForItem(String itemID) throws IOException {
        File inventory = ManagePMTextFiles.getInventoryFile();
        BufferedReader reader = new BufferedReader(new FileReader(inventory));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length >= 3 && parts[0].trim().equals(itemID.trim())) {
                reader.close();
                return Double.parseDouble(parts[2].trim());
            }
        }
        reader.close();
        return 0.0;
    }

    public static void updatePRStatusToApproved(String reqID) throws IOException {
        File file = ManagePMTextFiles.getPrFile();
        List<String> lines = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.startsWith(reqID + "|")) {
                String[] parts = line.split("\\|");
                parts[10] = "Approved";
                lines.add(String.join("|", parts));
            } else {
                lines.add(line);
            }
        }
        reader.close();

        ManagePMTextFiles.writeLines(file, lines);
    }

 public void loadPo(DefaultTableModel model) {
    File file = ManagePMTextFiles.getPoFile();
    model.setRowCount(0);

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split("\\|");

            if (data.length >= 12) {
                model.addRow(new Object[]{
                    data[0], // PO ID
                    data[1], // PR ID
                    data[2], // Item ID
                    data[4], // Supplier ID
                    data[3], // Quantity
                    data[5], // Raised By
                    data[8], // Status
                    data[11] // ✅ Total Price
                });
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error loading Purchase Orders: " + e.getMessage());
    }
}
    public static void updatePOByID(String poID, String itemID, String qtyStr, String supplierID, String status) {
        File file = ManagePMTextFiles.getPoFile();

        try {
            List<String> lines = new ArrayList<>();
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith(poID + "|")) {
                    String[] parts = line.split("\\|");
                    parts[2] = itemID;
                    parts[3] = qtyStr;
                    parts[4] = supplierID;
                    parts[8] = status;
                    lines.add(String.join("|", parts));
                } else {
                    lines.add(line);
                }
            }
            reader.close();

            ManagePMTextFiles.writeLines(file, lines);
            JOptionPane.showMessageDialog(null, "PO updated successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error updating PO: " + e.getMessage());
        }
    }

    public static void deletePOByID(String poID) {
        File file = ManagePMTextFiles.getPoFile();

        try {
            List<String> lines = new ArrayList<>();
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.startsWith(poID + "|")) {
                    lines.add(line);
                }
            }
            reader.close();

            ManagePMTextFiles.writeLines(file, lines);
            JOptionPane.showMessageDialog(null, "PO deleted successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error deleting PO: " + e.getMessage());
        }
    }

    public static void loadPendingPRs(DefaultTableModel model) {
        model.setRowCount(0);
        File prFile = ManagePMTextFiles.getPrFile();
        File inventoryFile = ManagePMTextFiles.getInventoryFile();

        try (
            BufferedReader prReader = new BufferedReader(new FileReader(prFile));
            BufferedReader invReader = new BufferedReader(new FileReader(inventoryFile))
        ) {
            Map<String, Double> itemPrices = new HashMap<>();
            String invLine;

            while ((invLine = invReader.readLine()) != null) {
                String[] invParts = invLine.split("\\|");
                if (invParts.length >= 3) {
                    String itemId = invParts[0].trim();
                    double price = Double.parseDouble(invParts[2].trim());
                    itemPrices.put(itemId, price);
                }
            }

            String line;
            while ((line = prReader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 11 && parts[10].trim().equalsIgnoreCase("Pending")) {
                    String prID = parts[0].trim();
                    String supplierID = parts[6].trim();
                    String itemID = parts[2].trim();
                    String itemName = parts[3].trim();
                    int qty = Integer.parseInt(parts[4].trim());
                    double price = itemPrices.getOrDefault(itemID, 0.0);
                    double total = qty * price;

                    Vector<Object> row = new Vector<>();
                    row.add(prID);
                    row.add(supplierID);
                    row.add(itemID);
                    row.add(itemName);
                    row.add(qty);
                    row.add(String.format("%.2f", total));
                    model.addRow(row);
                }
            }
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error loading pending PRs: " + e.getMessage());
        }
    }
}
