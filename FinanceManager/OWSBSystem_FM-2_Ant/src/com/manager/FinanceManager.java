package com.manager;

import com.utils.FileHandler;
import sharing_utilities.SharedPaths;
import java.util.*;
import java.io.*;

public class FinanceManager {
    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n===== Finance Manager Menu =====");
            System.out.println("1. View Purchase Orders");
            System.out.println("2. Approve/Reject Purchase Order");
            System.out.println("3. Modify Purchase Order");
            System.out.println("4. Process Payment");
            System.out.println("5. Generate Financial Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> viewPOs();
                case 2 -> updatePOStatus();
                case 3 -> modifyPO();
                case 4 -> processPayment();
                case 5 -> generateFinancialReport();
                case 6 -> {
                    System.out.println("Exiting FM Menu...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewPOs() {
        List<String> lines = FileHandler.readFile(SharedPaths.PO_FILE);
        if (lines.isEmpty()) {
            System.out.println("No Purchase Orders found.");
        } else {
            lines.forEach(System.out::println);
        }
    }

    private void updatePOStatus() {
        List<String> lines = FileHandler.readFile(SharedPaths.PO_FILE);
        System.out.print("Enter PO ID to update: ");
        String poId = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\|");
            if (parts.length == 12 && parts[0].equals(poId)) {
                System.out.print("Enter new FM Approval status (Approved/Rejected): ");
                parts[9] = scanner.nextLine().trim();
                lines.set(i, String.join("|", parts));
                found = true;
                break;
            }
        }

        if (found) {
            FileHandler.writeFile(SharedPaths.PO_FILE, lines);
            System.out.println("PO status updated.");
        } else {
            System.out.println("PO not found.");
        }
    }

    private void modifyPO() {
        List<String> lines = FileHandler.readFile(SharedPaths.PO_FILE);
        System.out.print("Enter PO ID to modify: ");
        String poId = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\|");
            if (parts.length == 12 && parts[0].equals(poId)) {
                System.out.print("Enter new quantity: ");
                String qtyStr = scanner.nextLine();
                if (!qtyStr.matches("\\d+")) {
                    System.out.println("Invalid quantity.");
                    return;
                }
                int newQty = Integer.parseInt(qtyStr);
                double unitPrice = Double.parseDouble(parts[11]) / Integer.parseInt(parts[3]);
                parts[3] = String.valueOf(newQty);
                parts[11] = String.format("%.2f", unitPrice * newQty);
                lines.set(i, String.join("|", parts));
                found = true;
                break;
            }
        }

        if (found) {
            FileHandler.writeFile(SharedPaths.PO_FILE, lines);
            System.out.println("PO quantity updated.");
        } else {
            System.out.println("PO not found.");
        }
    }

    private void processPayment() {
        List<String> lines = FileHandler.readFile(SharedPaths.PO_FILE);
        System.out.print("Enter PO ID to mark as Paid: ");
        String poId = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\|");
            if (parts.length == 12 && parts[0].equals(poId)) {
                parts[10] = "Paid";
                lines.set(i, String.join("|", parts));
                found = true;
                break;
            }
        }

        if (found) {
            FileHandler.writeFile(SharedPaths.PO_FILE, lines);
            System.out.println("PO marked as Paid.");
        } else {
            System.out.println("PO not found.");
        }
    }

    private void generateFinancialReport() {
        List<String> lines = FileHandler.readFile(SharedPaths.PO_FILE);
        List<String> report = new ArrayList<>();
        double totalPaid = 0;

        report.add("===== Financial Report =====");
        for (String line : lines) {
            String[] parts = line.split("\\|");
            if (parts.length == 12 && parts[9].equalsIgnoreCase("Approved") && parts[10].equalsIgnoreCase("Paid")) {
                report.add("PO ID: " + parts[0] + ", Supplier: " + parts[5] + ", Qty: " + parts[3] + ", Total: RM " + parts[11]);
                totalPaid += Double.parseDouble(parts[11]);
            }
        }

        report.add("\nTotal Amount Paid: RM " + String.format("%.2f", totalPaid));
        FileHandler.writeFile("src/resources/finance_report.txt", report);
        System.out.println("Report generated: src/resources/finance_report.txt");
    }
}
