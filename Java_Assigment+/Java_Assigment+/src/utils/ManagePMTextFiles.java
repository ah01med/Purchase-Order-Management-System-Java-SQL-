package utils;

import java.io.*;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.*;

public class ManagePMTextFiles {

    private static final String USER_FILE = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\users.txt";
    private static final String INVENTORY_FILE = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\inventory.txt";
    private static final String SUPPLIER_FILE = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\suppliers.txt";
    private static final String PR_FILE = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\prdata.txt";
    private static final String PO_FILE = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\pos.txt";
 public static File getPoFile() {
        return new File(PO_FILE);
    }

    public static File getPrFile() {
        return new File(PR_FILE);
    }

    public static File getInventoryFile() {
        return new File(INVENTORY_FILE);
    }
     public static void writeLines(File file, java.util.List<String> lines) throws java.io.IOException {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter(file, false))) {
            for (String l : lines) {
                writer.write(l);
                writer.newLine();
            }
        }
    }
    // USER
    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(USER_FILE))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 4) {
                    users.add(new User(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("User file not found.");
        }
        return users;
    }

    public static void saveUsers(List<User> users) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(USER_FILE))) {
            for (User user : users) {
                pw.println(user.getUserID() + "," + user.getUsername() + "," + user.getPassword() + "," + user.getRole());
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    // INVENTORY
    public static void loadItems(DefaultTableModel model) {
        model.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader(INVENTORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 9) {
                    model.addRow(new Object[]{
                        parts[0].trim(), // ID
                        parts[1].trim(), // Name
                        parts[2].trim(), // Price
                        parts[4].trim(), // Supplier Name
                        parts[7].trim(), // Quantity
                        parts[8].trim()  // Status
                    });
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // SUPPLIERS
    public static void loadSuppliers(DefaultTableModel model) {
        model.setRowCount(0);
        try (BufferedReader reader = new BufferedReader(new FileReader(SUPPLIER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 6) {
                    Vector<String> row = new Vector<>();
                    for (String part : parts) {
                        row.add(part.trim());
                    }
                    model.addRow(row);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading suppliers: " + e.getMessage());
        }
    }

    // PURCHASE REQUISITIONS
    public static void loadPRs(DefaultTableModel model) {
        model.setRowCount(0);
        try (BufferedReader reader = new BufferedReader(new FileReader(PR_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 11) {
                    Vector<String> row = new Vector<>();
                    for (String part : parts) {
                        row.add(part.trim());
                    }
                    model.addRow(row);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading PRs: " + e.getMessage());
        }
    }
}
