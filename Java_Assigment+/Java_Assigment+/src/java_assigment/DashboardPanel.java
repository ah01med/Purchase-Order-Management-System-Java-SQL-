package java_assigment;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;
import utils.ManagePMTextFiles;

public class DashboardPanel extends JPanel {
    private JLabel totalPOsLabel, pendingPRLabel, todayItemsLabel, topSupplierLabel, latestPOLabel;

    public DashboardPanel() {
        setLayout(new GridBagLayout()); 
        setBackground(new Color(28, 59, 87)); 

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(6, 1, 10, 10));
        statsPanel.setBackground(new Color(255, 228, 196));
       statsPanel.setPreferredSize(new Dimension(600, 500)); 

        totalPOsLabel = new JLabel();
        pendingPRLabel = new JLabel();
        todayItemsLabel = new JLabel();
        topSupplierLabel = new JLabel();
        latestPOLabel = new JLabel();

        Font font = new Font("Segoe UI", Font.BOLD, 16);
        for (JLabel lbl : Arrays.asList(totalPOsLabel, pendingPRLabel, todayItemsLabel, topSupplierLabel, latestPOLabel)) {
            lbl.setFont(font);
            lbl.setForeground(new Color(28, 59, 87));
            statsPanel.add(lbl);
        }

        add(statsPanel);
        loadDashboardStats();
    }

    private void loadDashboardStats() {
        int totalPOs = 0;
        int todayItems = 0;
        Map<String, Integer> supplierCounts = new HashMap<>();
        String latestPO = "";

        String today = LocalDate.now().toString();

        try (BufferedReader br = new BufferedReader(new FileReader(ManagePMTextFiles.getPoFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                totalPOs++;
                String[] parts = line.split("\\|");

                if (parts.length >= 9) {
                    latestPO = line;
                    String orderDate = parts[6];
                    String supplier = parts[4];

                    if (orderDate.equals(today)) {
                        todayItems++;
                    }

                    supplierCounts.put(supplier, supplierCounts.getOrDefault(supplier, 0) + 1);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading POs: " + e.getMessage());
        }

        int pendingPRs = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(ManagePMTextFiles.getPrFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains("|Pending")) {
                    pendingPRs++;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading PRs: " + e.getMessage());
        }

        String topSupplier = "N/A";
        int max = 0;
        for (Map.Entry<String, Integer> entry : supplierCounts.entrySet()) {
            if (entry.getValue() > max) {
                topSupplier = entry.getKey();
                max = entry.getValue();
            }
        }

        totalPOsLabel.setText("📦 Total Purchase Orders: " + totalPOs);
        pendingPRLabel.setText("🕒 Pending Requisitions: " + pendingPRs);
        todayItemsLabel.setText("📅 Items Ordered Today: " + todayItems);
        topSupplierLabel.setText("🏆 Top Supplier: " + topSupplier);

        if (!latestPO.isEmpty()) {
            String[] parts = latestPO.split("\\|");
            latestPOLabel.setText("🆕 Latest PO: " + parts[0] + " | Item: " + parts[2] + " | Qty: " + parts[3] + " | Supplier: " + parts[4]);
        }
    }
}
