package salesmanagement;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/*Encapsulation*/
public class SalesDataManager {

  
    public static void saveTransaction(String id, String type, String productName, int quantity, double price) {
        try (FileWriter writer = new FileWriter("C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\sales.txt", true)) {
            writer.write(id + "|" + type + "|" + productName + "|" + quantity + "|" + price + "|" + java.time.LocalDate.now() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

  
    public static List<String[]> loadTransactions() {
        List<String[]> transactions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\sales.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                transactions.add(line.split("\\|"));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}
