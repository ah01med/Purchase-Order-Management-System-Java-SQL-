/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main;

import com.manager.FinanceManagerGUI;
import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        // Start the Finance Manager GUI interface
        SwingUtilities.invokeLater(() -> {
            FinanceManagerGUI gui = new FinanceManagerGUI();
            gui.setVisible(true);
        });
    }
}
