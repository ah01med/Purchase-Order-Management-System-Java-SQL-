package PurchaseRequisition1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class PRFileHandler {

    private static final String PR_FILE_PATH = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\prdata.txt";

    // Save one PR to file
    public static void savePR(PurchaseRequisition2 pr) {
        File file = new File(PR_FILE_PATH);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.write(pr.toFileString());
            writer.newLine(); // better than "\n" for OS compatibility
            System.out.println("Purchase Requisition saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving PR: " + e.getMessage());
        }
    }

    // Optional: Clear PR data file (for resetting/testing)
    public static void clearPRFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PR_FILE_PATH))) {
            writer.write(""); // Overwrite with nothing
            System.out.println("PR file cleared.");
        } catch (IOException e) {
            System.err.println("Error clearing PR file: " + e.getMessage());
        }
    }
}
