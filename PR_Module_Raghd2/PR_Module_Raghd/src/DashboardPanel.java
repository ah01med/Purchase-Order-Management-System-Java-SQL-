package Dashbord;

/**
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import suppliermanagement.SupplierManagementForm;



/**
 *
 * @author rs954
 */
public class DashboardPanel extends javax.swing.JFrame {
    
    /**
     * Creates new form NewJFrame
     */
public DashboardPanel() {
    initComponents(); 
       loadMonthlyStats();
      this.setSize(904, 589); 
      this.setLocationRelativeTo(null);
          loadAlertsAndTasks();


    // Add mouse listener for ExitLabel (X button)
    ExitLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    ExitLabel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            System.exit(0);  // Close the program immediately
        }
        @Override
        public void mouseEntered(MouseEvent e) {
            ExitLabel.setForeground(Color.RED);  // Change color on hover
        }
        @Override
        public void mouseExited(MouseEvent e) {
            ExitLabel.setForeground(new Color(247, 239, 211)); // Reset to original color
        }
    });

    // Add mouse listener for OffLabel (Logout button)
    OffLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    OffLabel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            int result = JOptionPane.showConfirmDialog(
                DashboardPanel.this,
                "Do you want to logout?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            if (result == JOptionPane.YES_OPTION) {
                // Put your logout logic here, currently it exits the program:
                System.exit(0);
                // Or redirect to login screen instead of closing the app
            }
        }
        @Override
        public void mouseEntered(MouseEvent e) {
            OffLabel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); // Hover effect
        }
        @Override
        public void mouseExited(MouseEvent e) {
            OffLabel.setBorder(null);
        }
    });

}
/*Polymorphism*/
private boolean isTodaySalesExist(String filePath) {
    LocalDate today = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.contains(today.format(formatter))) {
                return true; // تم إدخال مبيعات اليوم
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return false;
}
private boolean isTodayPRExist(String prFilePath) {
    LocalDate today = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    try (BufferedReader reader = new BufferedReader(new FileReader(prFilePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.contains(today.format(formatter))) {
                return true; // يوجد PR اليوم
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return false;
}
private void loadAlertsAndTasks() {
    DefaultListModel<String> model = new DefaultListModel<>();

    // Check for today's date
    LocalDate today = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    String todayStr = today.format(formatter);

    // Check for today's sales
    File salesFile = new File("C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\sales.txt");
    boolean salesExist = false;
    try (BufferedReader br = new BufferedReader(new FileReader(salesFile))) {
        String line;
        while ((line = br.readLine()) != null) {
            if (line.contains(todayStr)) {
                salesExist = true;
                break;
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }

    if (!salesExist) {
        model.addElement("⚠ Sales data for today is missing");
    }

    // Check for today's PR
    File prFile = new File("C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\prdata.txt");
    boolean prExist = false;
    try (BufferedReader br = new BufferedReader(new FileReader(prFile))) {
        String line;
        while ((line = br.readLine()) != null) {
            if (line.contains(todayStr)) {
                prExist = true;
                break;
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }

    if (!prExist) {
        model.addElement("📝 Purchase Requisition for today is missing");
    }

    if (model.isEmpty()) {
        model.addElement("✅ No alerts. All tasks are up to date.");
    }

    AlertTasksList.setModel(model);
}


private void loadMonthlyStats() {
    String prFilePath = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\prdata.txt";
    String salesFilePath = "C:\\Users\\Khalef\\Documents\\NetBeansProjects\\shared_data\\sales.txt";

    int prCount = countRecordsThisMonth(prFilePath);
    int salesCount = countRecordsThisMonth(salesFilePath);

    prMonthLabel.setText(String.valueOf(prCount));
    salesMonthLabel.setText(String.valueOf(salesCount));
}
private int countRecordsThisMonth(String filePath) {
    int count = 0;
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM"); // يطابق السنة والشهر فقط
    String currentMonth = sdf.format(new Date());

    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = br.readLine()) != null) {
            // نفترض أن التاريخ موجود في بداية السطر أو يمكن استخراجه بسهولة
            if (line.contains(currentMonth)) {
                count++;
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }

    return count;
}




    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        mainPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        RequestTrackingButton = new javax.swing.JButton();
        InventoryMGButton = new javax.swing.JButton();
        SalesPurchaseButton = new javax.swing.JButton();
        DashboardPanelButton = new javax.swing.JButton();
        SupplierMGButton = new javax.swing.JButton();
        icon = new javax.swing.JLabel();
        OffLabel = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ExitLabel = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        AlertTasksList = new javax.swing.JList<>();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTextPane4 = new javax.swing.JTextPane();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        JLabel6 = new javax.swing.JLabel();
        prMonthLabel = new javax.swing.JLabel();
        salesMonthLabel = new javax.swing.JLabel();
        AddItemButton = new javax.swing.JButton();
        AddSalesRecordButton = new javax.swing.JButton();
        AddSupplierButton = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel4.setText("jLabel4");

        jButton7.setText("jButton6");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(247, 239, 211));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mainPanel.setBackground(new java.awt.Color(247, 239, 211));

        jPanel1.setBackground(new java.awt.Color(28, 59, 87));

        jPanel9.setMinimumSize(new java.awt.Dimension(124, 50));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jLabel2.setFont(new java.awt.Font("Microsoft Uighur", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(247, 239, 211));
        jLabel2.setText("WELCOME,  SM");

        RequestTrackingButton.setBackground(new java.awt.Color(146, 209, 172));
        RequestTrackingButton.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        RequestTrackingButton.setForeground(new java.awt.Color(28, 59, 87));
        RequestTrackingButton.setText("Request Tracking");
        RequestTrackingButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RequestTrackingButton.setMaximumSize(new java.awt.Dimension(124, 50));
        RequestTrackingButton.setMinimumSize(new java.awt.Dimension(124, 50));
        RequestTrackingButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RequestTrackingButtonActionPerformed(evt);
            }
        });

        InventoryMGButton.setBackground(new java.awt.Color(146, 209, 172));
        InventoryMGButton.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        InventoryMGButton.setForeground(new java.awt.Color(28, 59, 87));
        InventoryMGButton.setText(" Inventory MG");
        InventoryMGButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        InventoryMGButton.setMaximumSize(new java.awt.Dimension(124, 50));
        InventoryMGButton.setMinimumSize(new java.awt.Dimension(124, 50));
        InventoryMGButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InventoryMGButtonActionPerformed(evt);
            }
        });

        SalesPurchaseButton.setBackground(new java.awt.Color(146, 209, 172));
        SalesPurchaseButton.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        SalesPurchaseButton.setForeground(new java.awt.Color(28, 59, 87));
        SalesPurchaseButton.setText("Sales&Purchase ");
        SalesPurchaseButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SalesPurchaseButton.setMaximumSize(new java.awt.Dimension(124, 50));
        SalesPurchaseButton.setMinimumSize(new java.awt.Dimension(124, 50));
        SalesPurchaseButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalesPurchaseButtonActionPerformed(evt);
            }
        });

        DashboardPanelButton.setBackground(new java.awt.Color(146, 209, 172));
        DashboardPanelButton.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        DashboardPanelButton.setForeground(new java.awt.Color(28, 59, 87));
        DashboardPanelButton.setText("Dashboard");
        DashboardPanelButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DashboardPanelButton.setMaximumSize(new java.awt.Dimension(124, 50));
        DashboardPanelButton.setMinimumSize(new java.awt.Dimension(124, 50));
        DashboardPanelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DashboardPanelButtonActionPerformed(evt);
            }
        });

        SupplierMGButton.setBackground(new java.awt.Color(146, 209, 172));
        SupplierMGButton.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        SupplierMGButton.setForeground(new java.awt.Color(28, 59, 87));
        SupplierMGButton.setText("Supplier MG");
        SupplierMGButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SupplierMGButton.setMaximumSize(new java.awt.Dimension(124, 50));
        SupplierMGButton.setMinimumSize(new java.awt.Dimension(124, 50));
        SupplierMGButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SupplierMGButtonActionPerformed(evt);
            }
        });

        icon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/acont.jpg"))); // NOI18N

        OffLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/inof.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(icon)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(OffLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(DashboardPanelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(InventoryMGButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(SalesPurchaseButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(RequestTrackingButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(SupplierMGButton, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(167, 167, 167))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(DashboardPanelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(InventoryMGButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SalesPurchaseButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(RequestTrackingButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(SupplierMGButton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(icon)
                    .addComponent(OffLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(28, 59, 87));

        jLabel1.setFont(new java.awt.Font("Andalus", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(247, 239, 211));
        jLabel1.setText("Omega Wholesale Sdn Bhd");

        ExitLabel.setFont(new java.awt.Font("Segoe UI Symbol", 0, 30)); // NOI18N
        ExitLabel.setForeground(new java.awt.Color(247, 239, 211));
        ExitLabel.setText("X");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/logo.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel6)
                .addGap(32, 32, 32)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 574, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 166, Short.MAX_VALUE)
                .addComponent(ExitLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(ExitLabel))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(247, 239, 211));

        jTextPane1.setBackground(new java.awt.Color(28, 59, 87));
        jTextPane1.setFont(new java.awt.Font("Andalus", 1, 18)); // NOI18N
        jTextPane1.setForeground(new java.awt.Color(247, 239, 211));
        jTextPane1.setText("Alert & Tasks Today");
        jScrollPane3.setViewportView(jTextPane1);

        jScrollPane2.setViewportView(AlertTasksList);

        jTextPane4.setBackground(new java.awt.Color(28, 59, 87));
        jTextPane4.setFont(new java.awt.Font("Andalus", 1, 18)); // NOI18N
        jTextPane4.setForeground(new java.awt.Color(247, 239, 211));
        jTextPane4.setText("Monthly Stats");
        jScrollPane6.setViewportView(jTextPane4);

        jLabel5.setFont(new java.awt.Font("Andalus", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(28, 59, 87));
        jLabel5.setText("Sales This Month :");
        jLabel5.setToolTipText("");

        JLabel6.setFont(new java.awt.Font("Andalus", 1, 14)); // NOI18N
        JLabel6.setForeground(new java.awt.Color(28, 59, 87));
        JLabel6.setText("PRs This Month :");
        JLabel6.setToolTipText("");

        prMonthLabel.setFont(new java.awt.Font("Andalus", 1, 14)); // NOI18N
        prMonthLabel.setText("PR");

        salesMonthLabel.setFont(new java.awt.Font("Andalus", 1, 14)); // NOI18N
        salesMonthLabel.setText("RM ");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(JLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(prMonthLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(salesMonthLabel)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JLabel6)
                    .addComponent(prMonthLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(salesMonthLabel))
                .addGap(30, 30, 30))
        );

        JLabel6.getAccessibleContext().setAccessibleName("");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                    .addComponent(jScrollPane3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane6))
                .addGap(41, 41, 41))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        AddItemButton.setBackground(new java.awt.Color(146, 209, 172));
        AddItemButton.setFont(new java.awt.Font("Andalus", 1, 14)); // NOI18N
        AddItemButton.setForeground(new java.awt.Color(28, 59, 87));
        AddItemButton.setText("+ Add Item");
        AddItemButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddItemButtonActionPerformed(evt);
            }
        });

        AddSalesRecordButton.setBackground(new java.awt.Color(146, 209, 172));
        AddSalesRecordButton.setFont(new java.awt.Font("Andalus", 1, 14)); // NOI18N
        AddSalesRecordButton.setForeground(new java.awt.Color(28, 59, 87));
        AddSalesRecordButton.setText("+ Add Sales Record");
        AddSalesRecordButton.setPreferredSize(new java.awt.Dimension(95, 29));
        AddSalesRecordButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddSalesRecordButtonActionPerformed(evt);
            }
        });

        AddSupplierButton.setBackground(new java.awt.Color(146, 209, 172));
        AddSupplierButton.setFont(new java.awt.Font("Andalus", 1, 14)); // NOI18N
        AddSupplierButton.setForeground(new java.awt.Color(28, 59, 87));
        AddSupplierButton.setText("+ Add Supplier");
        AddSupplierButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddSupplierButtonActionPerformed(evt);
            }
        });

        jPanel5.setBackground(new java.awt.Color(28, 59, 87));

        jLabel3.setBackground(new java.awt.Color(28, 59, 87));
        jLabel3.setFont(new java.awt.Font("Andalus", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(247, 239, 211));
        jLabel3.setText("Quick Actions");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addGap(175, 175, 175)
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(mainPanelLayout.createSequentialGroup()
                                        .addGap(8, 8, 8)
                                        .addComponent(AddSupplierButton, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(mainPanelLayout.createSequentialGroup()
                                            .addGap(8, 8, 8)
                                            .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(AddItemButton, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(AddSalesRecordButton, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(AddItemButton, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(AddSalesRecordButton, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(AddSupplierButton, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(119, 119, 119))))
        );

        getContentPane().add(mainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 910, 580));

        setSize(new java.awt.Dimension(918, 596));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void AddItemButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddItemButtonActionPerformed
           // TODO add your handling code here:
              new itemmanagement.ItemManagerForm().setVisible(true);
              dispose();
    }//GEN-LAST:event_AddItemButtonActionPerformed

    private void AddSalesRecordButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddSalesRecordButtonActionPerformed
        // TODO add your handling code here:
          new salesmanagement.SalesPurchaseForm().setVisible(true);
         dispose();
    }//GEN-LAST:event_AddSalesRecordButtonActionPerformed

    private void InventoryMGButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InventoryMGButtonActionPerformed
        // TODO add your handling code here:
         new itemmanagement.ItemManagerForm().setVisible(true);
          dispose();
    }//GEN-LAST:event_InventoryMGButtonActionPerformed

    private void DashboardPanelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DashboardPanelButtonActionPerformed
        // TODO add your handling code here:
        DashboardPanel dashboard = new DashboardPanel();
            dashboard.setVisible(true);
            dispose();
    }//GEN-LAST:event_DashboardPanelButtonActionPerformed

    private void RequestTrackingButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RequestTrackingButtonActionPerformed
        // TODO add your handling code here:
           new PurchaseRequisition1.RequestTrackingForm().setVisible(true);
         dispose();
           
    }//GEN-LAST:event_RequestTrackingButtonActionPerformed

    private void SalesPurchaseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalesPurchaseButtonActionPerformed
        // TODO add your handling code here:
         new salesmanagement.SalesPurchaseForm().setVisible(true);
         dispose();
    }//GEN-LAST:event_SalesPurchaseButtonActionPerformed

    private void AddSupplierButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddSupplierButtonActionPerformed
        // TODO add your handling code here:
        new SupplierManagementForm().setVisible(true);
           dispose();
    }//GEN-LAST:event_AddSupplierButtonActionPerformed

    private void SupplierMGButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SupplierMGButtonActionPerformed
        // TODO add your handling code here:
          new SupplierManagementForm().setVisible(true);
           dispose();
    }//GEN-LAST:event_SupplierMGButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    /**
     * @param args the command line arguments
     */
    /**
     * @param args the command line arguments
     */
    /**
     * @param args the command line arguments
     */
public static void main(String args[]) {
    /* Set the Nimbus look and feel */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(DashboardPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(() -> {
        new DashboardPanel().setVisible(true);
    });
}

        
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddItemButton;
    private javax.swing.JButton AddSalesRecordButton;
    private javax.swing.JButton AddSupplierButton;
    private javax.swing.JList<String> AlertTasksList;
    private javax.swing.JButton DashboardPanelButton;
    private javax.swing.JLabel ExitLabel;
    private javax.swing.JButton InventoryMGButton;
    private javax.swing.JLabel JLabel6;
    private javax.swing.JLabel OffLabel;
    private javax.swing.JButton RequestTrackingButton;
    private javax.swing.JButton SalesPurchaseButton;
    private javax.swing.JButton SupplierMGButton;
    private javax.swing.JLabel icon;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JTextPane jTextPane4;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel prMonthLabel;
    private javax.swing.JLabel salesMonthLabel;
    // End of variables declaration//GEN-END:variables
}