package inventoymanager2;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import FileHandler.InventoryFileService;
import model.InventoryItem;

import org.jfree.chart.JFreeChart;
import sharing_utilities.SharedPaths;

public class Report extends javax.swing.JPanel {

    private InventoryChartsPanel chartsPanel;

    public Report() {
        initComponents();
    
//    chartPanelPlaceholder.setPreferredSize(new Dimension(850, 450)); 
//
// 
//    exportBtn.addActionListener(evt -> {
//        JFileChooser chooser = new JFileChooser();
//        chooser.setSelectedFile(new java.io.File("InventoryReport.pdf"));
//        int result = chooser.showSaveDialog(Report.this);
//        if (result == JFileChooser.APPROVE_OPTION) {
//            exportReportAsPDF(chooser.getSelectedFile().getAbsolutePath());
//        }
//    });
//
//
//    loadInventoryStatistics();
//
//  
//    addChartsBelowStatistics();
//
//  
//    JPanel scrollContent = new JPanel();
//    scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
//    scrollContent.setBackground(new Color(250, 241, 214));
//    scrollContent.add(Box.createVerticalStrut(10));  // top padding
//    scrollContent.add(jLabel1);
//    scrollContent.add(Box.createVerticalStrut(10));
//    scrollContent.add(exportBtn);
//    scrollContent.add(Box.createVerticalStrut(10));
//    scrollContent.add(createStatsPanel());
//    scrollContent.add(Box.createVerticalStrut(10));
//    scrollContent.add(chartPanelPlaceholder);
//    scrollContent.add(Box.createVerticalStrut(20));
//
//    JScrollPane scrollPane = new JScrollPane(scrollContent);
//    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
//    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
//
// 
//    setLayout(new BorderLayout());
//    add(scrollPane, BorderLayout.CENTER);


  initComponents();

 
    chartPanelPlaceholder.setPreferredSize(new Dimension(850, 450)); 

 
    exportBtn.addActionListener(evt -> {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("InventoryReport.pdf"));
        int result = chooser.showSaveDialog(Report.this);
        if (result == JFileChooser.APPROVE_OPTION) {
            exportReportAsPDF(chooser.getSelectedFile().getAbsolutePath());
        }
    });

    loadInventoryStatistics();
    addChartsBelowStatistics();


    JPanel scrollContent = new JPanel();
    scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
    scrollContent.setBackground(new Color(250, 241, 214));
    scrollContent.setPreferredSize(new Dimension(900, 700)); // allow horizontal scroll

    scrollContent.add(Box.createVerticalStrut(10));
    scrollContent.add(jLabel1);
    scrollContent.add(Box.createVerticalStrut(10));
    scrollContent.add(exportBtn);
    scrollContent.add(Box.createVerticalStrut(10));
    scrollContent.add(createStatsPanel());
    scrollContent.add(Box.createVerticalStrut(10));
    scrollContent.add(chartPanelPlaceholder);
    scrollContent.add(Box.createVerticalStrut(20));

   
    JScrollPane scrollPane = new JScrollPane(scrollContent,
        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
        JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
    );

    setLayout(new BorderLayout());
    add(scrollPane, BorderLayout.CENTER);
      
    }
private JPanel createStatsPanel() {
    JPanel statsPanel = new JPanel(new GridLayout(4, 2, 15, 10));
    statsPanel.setBackground(new Color(250, 241, 214));

    statsPanel.add(new JLabel("Total Number of Items"));
    statsPanel.add(jLabel6);
    statsPanel.add(new JLabel("Total Quantity in Stock"));
    statsPanel.add(jLabel7);
    statsPanel.add(new JLabel("Number of Items in Low Stock"));
    statsPanel.add(jLabel8);
    statsPanel.add(new JLabel("Most Stock Item"));
    statsPanel.add(jLabel9);

    return statsPanel;
}
     private void addChartsBelowStatistics() {
        chartsPanel = new InventoryChartsPanel();
        chartPanelPlaceholder.setLayout(new BorderLayout());
        chartPanelPlaceholder.add(chartsPanel, BorderLayout.CENTER);
        chartPanelPlaceholder.revalidate();
        chartPanelPlaceholder.repaint();
    }

  private void loadInventoryStatistics() {
        List<InventoryItem> items = InventoryFileService.loadInventory();

        int totalItems = items.size();
        int totalQuantity = 0;
        int lowStockCount = 0;
        String mostStockItem = "";
        int maxQty = Integer.MIN_VALUE;

        for (InventoryItem item : items) {
            int qty = item.getQuantity();
            totalQuantity += qty;

            if (qty > maxQty) {
                maxQty = qty;
                mostStockItem = item.getItemName();
            }

            if (qty < item.getMinThreshold()) {
                lowStockCount++;
            }
        }

        jLabel6.setText(String.valueOf(totalItems));
        jLabel7.setText(String.valueOf(totalQuantity));
        jLabel8.setText(String.valueOf(lowStockCount));
        jLabel9.setText(mostStockItem);
    }


    public void exportReportAsPDF(String filePath) {
    String[] stats = {
        jLabel6.getText(),  // total items
        jLabel7.getText(),  // total quantity
        jLabel8.getText(),  // low stock count
        jLabel9.getText()   // most stock item
    };

    ManageReport.exportInventoryReport(
        filePath,
        stats,
        chartsPanel.getPieChart(),
        chartsPanel.getBarChart()
    );
}



    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        chartPanelPlaceholder = new javax.swing.JPanel();
        exportBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(250, 241, 214));

        jLabel1.setText("Inventory Statistics");

        jLabel2.setText("Total Number of Items");

        jLabel3.setText("Total Quantity in Stock");

        jLabel4.setText("Number of Items in Low Stock");

        jLabel5.setText("Most Stock Item");

        jLabel6.setText("jLabel6");

        jLabel7.setText("jLabel7");

        jLabel8.setText("jLabel8");

        jLabel9.setText("jLabel9");

        javax.swing.GroupLayout chartPanelPlaceholderLayout = new javax.swing.GroupLayout(chartPanelPlaceholder);
        chartPanelPlaceholder.setLayout(chartPanelPlaceholderLayout);
        chartPanelPlaceholderLayout.setHorizontalGroup(
            chartPanelPlaceholderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 523, Short.MAX_VALUE)
        );
        chartPanelPlaceholderLayout.setVerticalGroup(
            chartPanelPlaceholderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 194, Short.MAX_VALUE)
        );

        exportBtn.setBackground(new java.awt.Color(122, 200, 166));
        exportBtn.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        exportBtn.setForeground(new java.awt.Color(19, 65, 88));
        exportBtn.setText("export as PDF");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel8)
                                .addComponent(jLabel7))
                            .addComponent(jLabel9)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(exportBtn)
                                .addGap(78, 78, 78))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(chartPanelPlaceholder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel6)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(exportBtn)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jLabel7)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel9))
                .addGap(59, 59, 59)
                .addComponent(chartPanelPlaceholder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(48, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel chartPanelPlaceholder;
    private javax.swing.JButton exportBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}
