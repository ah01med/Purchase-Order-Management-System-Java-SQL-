package manager.ADMIN;

import java.io.*;
import java.util.*;
import model.Item;
import sharing_utilities.SharedPaths;

public class Items {

    private static final String INVENTORY_FILE = SharedPaths.INVENTORY_FILE;

    public List<Item> getAllItems() {
        List<Item> itemList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(INVENTORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\s*\\|\\s*");
                if (parts.length >= 9) {
                    String itemID = parts[0];
                    String itemName = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    String supplierID = parts[3];
                    int stockQuantity = Integer.parseInt(parts[7]);
                    itemList.add(new Item(itemID, itemName, price, supplierID, stockQuantity));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return itemList;
    }

    public void addItem(Item newItem) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(INVENTORY_FILE, true))) {
            String line = String.join(" | ",
                    newItem.getItemID(),
                    newItem.getItemName(),
                    String.valueOf(newItem.getPrice()),
                    newItem.getSupplierID(),
                    "Unknown Supplier Name",
                    "email@domain.com",
                    "2025-04-25", 
                    String.valueOf(newItem.getStockQuantity()),
                    "OK" 
            );
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean updateItem(Item updatedItem) {
        List<String> lines = new ArrayList<>();
        boolean updated = false;
        try (BufferedReader br = new BufferedReader(new FileReader(INVENTORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(updatedItem.getItemID() + " ")) {
                    line = updatedItem.toInventoryLine(line);  
                    updated = true;
                }
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (updated) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(INVENTORY_FILE))) {
                for (String l : lines) {
                    bw.write(l);
                    bw.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return updated;
    }

    public void deleteItem(String itemID) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(INVENTORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.startsWith(itemID + " ")) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(INVENTORY_FILE))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean itemExists(String itemID) {
        try (BufferedReader br = new BufferedReader(new FileReader(INVENTORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(itemID + " ")) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
