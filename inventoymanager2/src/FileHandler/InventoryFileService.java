package FileHandler;

import model.InventoryItem;
import model.PurchaseOrder;
import model.PurchaseRequisition;
import model.Supplier;
import sharing_utilities.Usershared;
import sharing_utilities.SharedPaths;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryFileService {

    // INVENTORY 

    public static List<InventoryItem> loadInventory() {
        List<InventoryItem> items = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.INVENTORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 10) {
                    try {
                        int quantity = (int) Math.round(Double.parseDouble(parts[2].trim()));
                        int minThreshold = (int) Math.round(Double.parseDouble(parts[7].trim()));
                        items.add(new InventoryItem(
                                parts[0].trim(),  
                                parts[1].trim(),  
                                quantity,
                                parts[3].trim(),  
                                parts[4].trim(),  
                                parts[5].trim(),  
                                parts[6].trim(),  
                                minThreshold,
                                parts[8].trim(),  
                                parts[9].trim()   
                        ));
                    } catch (NumberFormatException ex) {
                        System.err.println("⚠️ Skipping inventory line (number format): " + line);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return items;
    }

    public static void saveInventory(List<InventoryItem> items) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SharedPaths.INVENTORY_FILE))) {
            for (InventoryItem item : items) {
                bw.write(item.toTextFormat());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // PURCHASE ORDERS 

    public static List<PurchaseOrder> loadPurchaseOrders() {
        List<PurchaseOrder> pos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.PO_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 12) {
                    try {
                        pos.add(new PurchaseOrder(
                                parts[0].trim(), parts[1].trim(), parts[2].trim(), Integer.parseInt(parts[3].trim()),
                                parts[4].trim(), parts[5].trim(), parts[6].trim(), parts[7].trim(),
                                parts[8].trim(), parts[9].trim(), parts[10].trim(), Double.parseDouble(parts[11].trim())
                        ));
                    } catch (NumberFormatException e) {
                        System.err.println("⚠️ Invalid PO data format: " + line);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return pos;
    }

    // SUPPLIERS 

    public static List<Supplier> loadSuppliers() {
        List<Supplier> suppliers = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.SUPPLIER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    suppliers.add(new Supplier(
                        parts[0].trim(), 
                        parts[1].trim(), 
                        parts[2].trim(), 
                        parts[3].trim(), 
                        parts[4].trim(), 
                        parts[5].trim()  
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return suppliers;
    }

    //  UPDATED PO TRACKER 

    public static List<String> loadUpdatedPOIDs() {
        List<String> ids = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.UPDATED_PO_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                ids.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("⚠️ updatedPOs.txt not found. Proceeding with empty list.");
        }
        return ids;
    }

    public static void saveUpdatedPOIDs(List<String> ids) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SharedPaths.UPDATED_PO_FILE))) {
            for (String id : ids) {
                bw.write(id);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //  PURCHASE REQUISITIONS

    public static List<PurchaseRequisition> loadRequisitions() {
        List<PurchaseRequisition> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.PR_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 11) {
                    try {
                        int quantity = Integer.parseInt(parts[4].trim());
                        list.add(new PurchaseRequisition(
                                parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim(),
                                quantity, parts[5].trim(), parts[6].trim(), parts[7].trim(),
                                parts[8].trim(), parts[9].trim(), parts[10].trim()
                        ));
                    } catch (NumberFormatException e) {
                        System.err.println("⚠️ Skipping PR due to quantity error: " + line);
                    }
                } else {
                    System.err.println("⚠️ Skipping incomplete PR line: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    //  USERS 

    public static List<Usershared> loadUsers() {
        List<Usershared> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.USER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 4) {
                    users.add(new Usershared(
                        parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim()
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
}
