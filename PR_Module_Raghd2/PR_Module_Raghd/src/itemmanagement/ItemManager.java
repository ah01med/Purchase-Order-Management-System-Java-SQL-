package itemmanagement;

import sharing_utilities.SharedPaths;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ItemManager {

    private static final String ITEM_FILE = SharedPaths.INVENTORY_FILE;

    // Get all items from the inventory file
    public static List<Items> getAllItems() {
        List<Items> items = new ArrayList<>();
        File file = new File(ITEM_FILE);
        if (!file.exists()) return items;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 9) {
                    String itemID = parts[0].trim();
                    String itemName = parts[1].trim();
                    double price = Double.parseDouble(parts[2].trim());
                    String supplierID = parts[3].trim();
                    String supplierName = parts[4].trim();
                    String supplierEmail = parts[5].trim();
                    String date = parts[6].trim();
                    int quantity = Integer.parseInt(parts[7].trim());
                    String status = parts[8].trim();

                    Items item = new Items(itemID, itemName, price, supplierID, supplierName, supplierEmail, date, quantity, status);
                    items.add(item);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return items;
    }

    
    public static void addItem(Items item) throws IOException {
        if (item.getItemName().isEmpty() || item.getPrice() <= 0) {
            throw new IllegalArgumentException("Invalid item name or price.");
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ITEM_FILE, true))) {
            bw.write(item.toFileString());
            bw.newLine();
        }
    }

    
    public static boolean deleteItem(String itemID) {
        File file = new File(ITEM_FILE);
        if (!file.exists()) return false;

        List<String> lines = new ArrayList<>();
        boolean deleted = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 1 && !parts[0].trim().equals(itemID)) {
                    lines.add(line);
                } else {
                    deleted = true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (String l : lines) writer.println(l);
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return deleted;
    }

    
    public static String generateNewItemID() {
        int maxID = 0;
        List<Items> items = getAllItems();
        for (Items item : items) {
            try {
                int id = Integer.parseInt(item.getItemID().replace("ITM", ""));
                if (id > maxID) maxID = id;
            } catch (NumberFormatException ignored) {}
        }
        return String.format("ITM%03d", maxID + 1);
    }

    public static boolean updateItem(Items updatedItem) {
        File file = new File(ITEM_FILE);
        if (!file.exists()) return false;

        List<String> lines = new ArrayList<>();
        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 1 && parts[0].trim().equals(updatedItem.getItemID())) {
                    lines.add(updatedItem.toFileString());
                    updated = true;
                } else {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (String l : lines) writer.println(l);
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return updated;
    }
}
