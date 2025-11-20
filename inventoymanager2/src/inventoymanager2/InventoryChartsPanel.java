
package inventoymanager2;

import FileHandler.InventoryFileService;
import model.InventoryItem;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

/**
 * A panel to display Pie and Bar charts of inventory items.
 */
public class InventoryChartsPanel extends JPanel {

    private JFreeChart pieChart;
    private JFreeChart barChart;

    public InventoryChartsPanel() {
        setLayout(new GridLayout(1, 2, 10, 10));
        setBackground(new Color(250, 241, 214));

        pieChart = createPieChart();
        barChart = createBarChart();

        add(new ChartPanel(pieChart));
        add(new ChartPanel(barChart));
    }

    private JFreeChart createPieChart() {
        DefaultPieDataset dataset = new DefaultPieDataset();
        Map<String, Integer> itemQuantities = getTopInventoryItems(5);

        for (Map.Entry<String, Integer> entry : itemQuantities.entrySet()) {
            dataset.setValue(entry.getKey(), entry.getValue());
        }

        return ChartFactory.createPieChart("Top 5 Inventory Items", dataset, true, true, false);
    }

    private JFreeChart createBarChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Map<String, Integer> itemQuantities = getTopInventoryItems(5);

        for (Map.Entry<String, Integer> entry : itemQuantities.entrySet()) {
            dataset.addValue(entry.getValue(), "Quantity", entry.getKey());
        }

        return ChartFactory.createBarChart(
                "Top 5 Inventory Quantities",
                "Item",
                "Quantity",
                dataset
        );
    }

    private Map<String, Integer> getTopInventoryItems(int topN) {
        List<InventoryItem> items = InventoryFileService.loadInventory();
        return items.stream()
                .collect(Collectors.toMap(
                        InventoryItem::getItemName,
                        InventoryItem::getQuantity,
                        Integer::sum
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(topN)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public JFreeChart getPieChart() {
        return pieChart;
    }

    public JFreeChart getBarChart() {
        return barChart;
    }
}
