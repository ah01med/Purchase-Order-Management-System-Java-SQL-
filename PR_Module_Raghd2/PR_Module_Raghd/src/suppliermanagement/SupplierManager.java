package suppliermanagement;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierManager {

    private static final String SUPPLIER_FILE = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\suppliers.txt";
    private static final String INVENTORY_FILE = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\inventory.txt";

    public static List<Supplier> getAllSuppliers() {
        List<Supplier> suppliers = new ArrayList<>();
        File file = new File(SUPPLIER_FILE);
        if (!file.exists()) return suppliers;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    suppliers.add(new Supplier(
                        parts[0].trim(), parts[1].trim(), parts[2].trim(),
                        parts[3].trim(), parts[4].trim(), parts[5].trim()
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return suppliers;
    }
/*Abstraction*/
    public static void addSupplier(Supplier supplier) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SUPPLIER_FILE, true))) {
            bw.write(supplier.toFileString().trim());
            bw.newLine();
        }
    }

    public static boolean deleteSupplier(String supplierID) {
        File file = new File(SUPPLIER_FILE);
        if (!file.exists()) return false;

        List<String> lines = new ArrayList<>();
        boolean deleted = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.startsWith(supplierID + "|")) {
                    lines.add(line.trim());
                } else {
                    deleted = true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return deleted;
    }

    public static boolean updateSupplier(Supplier updatedSupplier) {
        File file = new File(SUPPLIER_FILE);
        if (!file.exists()) return false;

        List<String> lines = new ArrayList<>();
        boolean updated = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(updatedSupplier.getSupplierID() + "|")) {
                    String newLine = updatedSupplier.getSupplierID() + "|" +
                            updatedSupplier.getName() + "|" +
                            updatedSupplier.getCompany() + "|" +
                            updatedSupplier.getContactNo() + "|" +
                            updatedSupplier.getEmail() + "|" +
                            updatedSupplier.getAddress();
                    lines.add(newLine);
                    updated = true;
                    System.out.println("Updated suppliers.txt line: " + newLine);
                } else {
                    lines.add(line.trim());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String l : lines) {
                pw.println(l);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        List<String> updatedInventory = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(INVENTORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length >= 5 && parts[3].trim().equals(updatedSupplier.getSupplierID().trim())) {
                    String[] newParts = new String[10];
                    for (int i = 0; i < 10; i++) {
                        newParts[i] = (i < parts.length) ? parts[i].trim() : "";
                    }

                    newParts[4] = updatedSupplier.getName();     
                    newParts[5] = updatedSupplier.getEmail();    
                    newParts[6] = updatedSupplier.getAddress(); 

                   
                    int lastIndex = newParts.length - 1;
                    while (lastIndex >= 0 && newParts[lastIndex].isEmpty()) {
                        lastIndex--;
                    }
                    String[] trimmedParts = java.util.Arrays.copyOfRange(newParts, 0, lastIndex + 1);
                    line = String.join("|", trimmedParts);

                    System.out.println("Synced inventory.txt line: " + line);
                }

                updatedInventory.add(line.trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(INVENTORY_FILE, false))) {
            for (String l : updatedInventory) {
                pw.println(l);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return updated;
    }

    public static String generateSupplierID() {
        List<Supplier> suppliers = getAllSuppliers();
        int maxNum = 0;

        for (Supplier s : suppliers) {
            try {
                int num = Integer.parseInt(s.getSupplierID().replace("SUP", ""));
                if (num > maxNum) maxNum = num;
            } catch (NumberFormatException ignored) {}
        }

        return String.format("SUP%03d", maxNum + 1);
    }
}