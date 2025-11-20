package com.manager;

import sharing_utilities.SharedPaths;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.print.*;
import java.io.*;

public class FinancialReportPanel extends JPanel {

    private JTable reportTable;
    private SignaturePanelFM signaturePanel;
    private JPanel signatureContainer;
    private JButton printButton;

    public FinancialReportPanel(String poId) {
        setLayout(new BorderLayout());
        setBackground(new Color(250, 242, 209));

        // Header
        JLabel title = new JLabel("Financial Report", SwingConstants.CENTER);
        title.setFont(new Font("Andalus", Font.BOLD, 20));
        title.setForeground(new Color(28, 59, 87));
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(146, 209, 172));
        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

        // Table
        reportTable = new JTable(new DefaultTableModel(
            new Object[][] {},
            new String[] { "PO ID", "DATE", "SUPPLIER", "ITEM", "QUANTITY", "UNIT PRICE", "TOTAL PRICE", "STATUS", "PAID" }
        ));
        JScrollPane scrollPane = new JScrollPane(reportTable);
        add(scrollPane, BorderLayout.CENTER);

        // Signature and Print
        signaturePanel = new SignaturePanelFM();
        signaturePanel.setPreferredSize(new Dimension(200, 80));

        signatureContainer = new JPanel(new BorderLayout());
        signatureContainer.setPreferredSize(new Dimension(200, 90));
        signatureContainer.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        signatureContainer.add(signaturePanel, BorderLayout.CENTER);

        printButton = new JButton("Print");
        printButton.setBackground(new Color(146, 209, 172));
        printButton.addActionListener(e -> handlePrint());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(250, 242, 209));
        bottomPanel.add(signatureContainer);
        bottomPanel.add(printButton);

        add(bottomPanel, BorderLayout.SOUTH);

        loadReportData(poId);
    }

    private void loadReportData(String poId) {
        DefaultTableModel model = (DefaultTableModel) reportTable.getModel();
        model.setRowCount(0); 

        try (BufferedReader br = new BufferedReader(new FileReader(SharedPaths.PO_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 12) {
                    String id = parts[0];
                    String pmStatus = parts[8];
                    String fmStatus = parts[9];
                    String paid = parts[10];
                    if (pmStatus.equalsIgnoreCase("Approved") &&
                        fmStatus.equalsIgnoreCase("Approved") &&
                        paid.equalsIgnoreCase("Paid") &&
                        (poId.isEmpty() || id.equals(poId))) {

                        double totalPrice = Double.parseDouble(parts[11]);
                        int qty = Integer.parseInt(parts[3]);
                        double unitPrice = qty > 0 ? totalPrice / qty : 0;

                        model.addRow(new Object[] {
                            id, parts[7], parts[5], parts[2],
                            parts[3], String.format("%.2f", unitPrice),
                            String.format("%.2f", totalPrice), parts[9], parts[10]
                        });
                    }
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }

    private void handlePrint() {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Financial Report");

        job.setPrintable((graphics, pageFormat, pageIndex) -> {
            if (pageIndex > 0) return Printable.NO_SUCH_PAGE;
            Graphics2D g2 = (Graphics2D) graphics;
            g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
            this.printAll(g2);
            return Printable.PAGE_EXISTS;
        });

        if (job.printDialog()) {
            try {
                job.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Print failed: " + ex.getMessage());
            }
        }
    }
}
