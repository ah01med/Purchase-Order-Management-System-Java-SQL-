package inventoymanager2;

import FileHandler.InventoryFileService;
import model.InventoryItem;
import model.PurchaseOrder;
import model.PurchaseRequisition;
import sharing_utilities.Usershared;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

public class DashboardPanel extends JPanel {

    public DashboardPanel() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(250, 241, 214));

        JPanel kpiPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        kpiPanel.setBackground(new Color(250, 241, 214));

        kpiPanel.add(createKpiCard("Total POs", String.valueOf(countTotalPOs())));
        kpiPanel.add(createKpiCard("Inventory Items", String.valueOf(countInventoryItems())));
        kpiPanel.add(createKpiCard("Low Stock", String.valueOf(countLowStock())));
        kpiPanel.add(createKpiCard("Verified Orders", String.valueOf(countVerifiedOrders())));

        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        contentPanel.setBackground(new Color(250, 241, 214));
        contentPanel.add(new JScrollPane(createRecentPurchaseTable()));
        contentPanel.add(createPieChartPanel());

        add(kpiPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createKpiCard(String title, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(44, 62, 80));
        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel number = new JLabel(value, SwingConstants.CENTER);
        number.setForeground(Color.WHITE);
        number.setFont(new Font("Segoe UI", Font.BOLD, 24));

        panel.add(label, BorderLayout.NORTH);
        panel.add(number, BorderLayout.CENTER);
        return panel;
    }

    private JTable createRecentPurchaseTable() {
        String[] columns = {"PO ID", "Approved By", "Date", "Amount", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<PurchaseOrder> orders = InventoryFileService.loadPurchaseOrders();
        List<PurchaseRequisition> requisitions = InventoryFileService.loadRequisitions();
        List<Usershared> users = InventoryFileService.loadUsers();

        for (PurchaseOrder po : orders) {
            boolean isVerified = "Approved".equalsIgnoreCase(po.getPmStatus()) &&
                                 "Approved".equalsIgnoreCase(po.getFmStatus());
            String status = isVerified ? "Verified" : "Pending";

            String prID = po.getPrID();
            String requesterID = requisitions.stream()
                    .filter(pr -> pr.getPrID().equalsIgnoreCase(prID))
                    .map(PurchaseRequisition::getRequesterID)
                    .findFirst()
                    .orElse("N/A");

            String username = users.stream()
                    .filter(u -> u.getUserID().equalsIgnoreCase(requesterID))
                    .map(Usershared::getUsername)
                    .findFirst()
                    .orElse(requesterID); 

            model.addRow(new Object[]{
                po.getPoID(),
                username,
                po.getOrderDate(),
                String.format("RM %.2f", po.getTotalPrice()),
                status
            });
        }

        JTable table = new JTable(model);
        table.setBackground(new Color(19, 65, 88));
        table.setForeground(new Color(122, 200, 166));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(20);

        return table;
    }

    private JPanel createPieChartPanel() {
        DefaultPieDataset dataset = new DefaultPieDataset();
        Map<String, Integer> itemQuantities = new HashMap<>();

        for (InventoryItem item : InventoryFileService.loadInventory()) {
            itemQuantities.put(item.getItemName(), item.getQuantity());
        }

        itemQuantities.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(5)
                .forEach(entry -> dataset.setValue(entry.getKey(), entry.getValue()));

        JFreeChart chart = ChartFactory.createPieChart("Top 5 Inventory Items", dataset, true, true, false);
        return new ChartPanel(chart);
    }

    // KPI METRICS 

    private int countTotalPOs() {
        return InventoryFileService.loadPurchaseOrders().size();
    }

    private int countInventoryItems() {
        return InventoryFileService.loadInventory().size();
    }

    private int countLowStock() {
        return (int) InventoryFileService.loadInventory().stream()
                .filter(i -> i.getQuantity() < i.getMinThreshold())
                .count();
    }

    private int countVerifiedOrders() {
        return (int) InventoryFileService.loadPurchaseOrders().stream()
                .filter(po -> "Approved".equalsIgnoreCase(po.getPmStatus()) &&
                              "Approved".equalsIgnoreCase(po.getFmStatus()))
                .count();
    }
}
