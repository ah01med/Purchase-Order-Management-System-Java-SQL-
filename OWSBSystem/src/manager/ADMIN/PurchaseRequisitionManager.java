package model;

import java.io.*;
import java.util.*;
import sharing_utilities.SharedPaths;

public class PurchaseRequisitionManager {
    private static final String FILE_PATH = SharedPaths.PR_FILE;

    // Load PRs from file
    public static List<APurchaseRequisition> loadPRs() {
        List<APurchaseRequisition> prs = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(FILE_PATH))) {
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

    // Save PRs to file
    public static void savePRs(List<APurchaseRequisition> prs) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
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

    // Generate new PR ID (auto-increment)
    public String generateNewPRID() {
        List<APurchaseRequisition> prs = loadPRs();
        int max = 0;
        for (APurchaseRequisition pr : prs) {
            try {
                int id = Integer.parseInt(pr.getPrID().replace("PR", ""));
                if (id > max) max = id;
            } catch (NumberFormatException ignored) {}
        }
        return "PR" + String.format("%03d", max + 1);
    }
}
