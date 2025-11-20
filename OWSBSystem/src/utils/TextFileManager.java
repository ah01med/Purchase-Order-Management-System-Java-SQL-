package utils;

import java.io.*;
import java.util.*;
import model.*;
import java.time.LocalDate;
import sharing_utilities.SharedPaths;

public class TextFileManager {

    private static final String USER_FILE = SharedPaths.USER_FILE;
    private static final String INVENTORY_FILE = SharedPaths.INVENTORY_FILE;
    private static final String SUPPLIER_FILE = SharedPaths.SUPPLIER_FILE;
    private static final String PR_FILE = SharedPaths.PR_FILE;
    private static final String PO_FILE = SharedPaths.PO_FILE;
    private static final String ACTIVITY_LOG_FILE = SharedPaths.ACTIVITY_LOG;

    // USER MANAGEMENT
    public static void saveUsers(List<User> users) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(USER_FILE))) {
            for (User user : users) {
                pw.println(user.getUserID() + "," + user.getUsername() + "," + user.getPassword() + "," + user.getRole());
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(USER_FILE))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 4) {
                    users.add(new User(
                        parts[0].trim(),
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim()
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("User file not found, starting fresh.");
        }
        return users;
    }

    // ITEM MANAGEMENT
    public static List<Item> loadItems() {
        List<Item> items = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(INVENTORY_FILE))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split("\\s*\\|\\s*");
                if (parts.length >= 9) {
                    String itemID = parts[0];
                    String itemName = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    String supplierID = parts[3];
                    int stockQty = Integer.parseInt(parts[7]);

                    items.add(new Item(itemID, itemName, price, supplierID, stockQty));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("inventory.txt not found. Starting with empty item list.");
        }
        return items;
    }

    // SUPPLIER MANAGEMENT
    public static void saveSuppliers(List<ASupplier> suppliers) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SUPPLIER_FILE))) {
            for (ASupplier s : suppliers) {
                writer.println(
                    s.getSupplierID() + " | " +
                    s.getSupplierName() + " | " +
                    s.getSupplierCompany() + " | " +
                    s.getSupplierPhone() + " | " +
                    s.getSupplierEmail() + " | " +
                    s.getSupplierAddress()
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<ASupplier> loadSuppliers() {
        List<ASupplier> suppliers = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(SUPPLIER_FILE))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split("\\s*\\|\\s*");
                if (parts.length == 6) {
                    suppliers.add(new ASupplier(
                        parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Supplier file not found.");
        }
        return suppliers;
    }

    // PURCHASE REQUISITION
    public static List<APurchaseRequisition> loadPRs() {
        List<APurchaseRequisition> prs = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(PR_FILE))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split("\\|");
                if (parts.length == 11) {
                    prs.add(new APurchaseRequisition(
                        parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim(),
                        Integer.parseInt(parts[4].trim()), parts[5].trim(), parts[6].trim(),
                        parts[7].trim(), parts[8].trim(), parts[9].trim(), parts[10].trim()
                    ));
                } else {
                    System.out.println("Skipping invalid PR line: " + Arrays.toString(parts));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("PR file not found, starting fresh.");
        }
        return prs;
    }

    public static void savePRs(List<APurchaseRequisition> prs) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(PR_FILE))) {
            for (APurchaseRequisition pr : prs) {
                pw.println(String.join("|",
                    pr.getPrID(), pr.getSalesManagerID(), pr.getItemID(), pr.getItemName(),
                    String.valueOf(pr.getQuantity()), pr.getRequestDate(), pr.getSupplierID(),
                    pr.getSupplierCompany(), pr.getSupplierEmail(), pr.getSubmissionDate(), pr.getStatus()
                ));
            }
        } catch (IOException e) {
            System.out.println("Error saving purchase requisitions: " + e.getMessage());
        }
    }

    // PURCHASE ORDERS
    public static List<APurchaseOrder> loadPOs() {
        List<APurchaseOrder> pos = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(PO_FILE))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split("\\|");
                if (parts.length == 12) {
                    pos.add(new APurchaseOrder(
                        parts[0].trim(), parts[1].trim(), parts[2].trim(),
                        Integer.parseInt(parts[3].trim()), parts[4].trim(), parts[5].trim(),
                        parts[6].trim(), parts[7].trim(), parts[8].trim(),
                        parts[9].trim(), parts[10].trim(),
                        Double.parseDouble(parts[11].trim())
                    ));
                } else {
                    System.out.println("Skipping malformed PO line: " + Arrays.toString(parts));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("PO file not found, starting fresh.");
        }
        return pos;
    }

    public static void savePOs(List<APurchaseOrder> pos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(PO_FILE))) {
            for (APurchaseOrder po : pos) {
                pw.println(String.join("|",
                    po.getPoID(), po.getPrID(), po.getItemID(),
                    String.valueOf(po.getQuantity()), po.getSupplierID(), po.getSupplierName(),
                    po.getRequestDate(), po.getOrderDate(), po.getPmApproved(),
                    po.getFmApproved(), po.getPaymentStatus(),
                    String.valueOf(po.getTotalPrice())
                ));
            }
        } catch (IOException e) {
            System.out.println("Error saving Purchase Orders: " + e.getMessage());
        }
    }

    // ACTIVITY LOGGING
    public static void logActivity(String message) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ACTIVITY_LOG_FILE, true))) {
            pw.println(LocalDate.now() + "," + message);
        } catch (IOException e) {
            System.out.println("Error writing activity log: " + e.getMessage());
        }
    }
}
