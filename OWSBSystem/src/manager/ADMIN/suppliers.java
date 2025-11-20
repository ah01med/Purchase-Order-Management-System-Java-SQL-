///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package manager.ADMIN;
//import java.util.Iterator;
//import model.Supplier;
//import utils.TextFileManager;
//import java.util.List;
///**
// *
// * @author User
// */
//public class suppliers {
//  public List<Supplier> getAllSuppliers() {
//        return TextFileManager.loadSuppliers();
//    }
//
//    public void addSupplier(Supplier newSupplier) {
//        List<Supplier> suppliers = TextFileManager.loadSuppliers();
//        suppliers.add(newSupplier);
//        TextFileManager.saveSuppliers(suppliers);
//        TextFileManager.logActivity("Added supplier: " + newSupplier.getSupplierName());
//    }
//
//    public void updateSupplier(Supplier updatedSupplier) {
//        List<Supplier> suppliers = TextFileManager.loadSuppliers();
//        for (Supplier s : suppliers) {
//          if (s.getSupplierID().equals(updatedSupplier.getSupplierID())) {
//    s.setSupplierName(updatedSupplier.getSupplierName());
//    s.setSupplierPhone(updatedSupplier.getSupplierPhone()); // ← أضف هذا
//    break;
//            }
//        }
//        TextFileManager.saveSuppliers(suppliers);
//        TextFileManager.logActivity("Updated supplier: " + updatedSupplier.getSupplierName());
//    }
//
//    public void deleteSupplier(String supplierID) {
//        List<Supplier> suppliers = TextFileManager.loadSuppliers();
//        suppliers.removeIf(s -> s.getSupplierID().equals(supplierID));
//        TextFileManager.saveSuppliers(suppliers);
//        TextFileManager.logActivity("Deleted supplier: " + supplierID);
//    }
//
//    public String generateSupplierID() {
//        List<Supplier> suppliers = TextFileManager.loadSuppliers();
//        int max = 0;
//        for (Supplier s : suppliers) {
//            try {
//                int id = Integer.parseInt(s.getSupplierID().replace("S", ""));
//                if (id > max) max = id;
//            } catch (NumberFormatException e) {
//                // Ignore malformed IDs
//            }
//        }
//        return "S" + String.format("%03d", max + 1);
//    }
//}
package manager.ADMIN;

import java.util.List;
import model.ASupplier;
import utils.TextFileManager;

/**
 * Supplier management class for Admin module
 */
public class suppliers {

    // Return all suppliers
    public List<ASupplier> getAllSuppliers() {
        return TextFileManager.loadSuppliers();
    }

    // Add a supplier
    public void addSupplier(ASupplier newSupplier) {
        List<ASupplier> suppliers = TextFileManager.loadSuppliers();
        suppliers.add(newSupplier);
        TextFileManager.saveSuppliers(suppliers);
        TextFileManager.logActivity("Added supplier: " + newSupplier.getSupplierName());
    }

    // Update a supplier
    public void updateSupplier(ASupplier updatedSupplier) {
        List<ASupplier> suppliers = TextFileManager.loadSuppliers();
        for (ASupplier s : suppliers) {
            if (s.getSupplierID().equals(updatedSupplier.getSupplierID())) {
                s.setSupplierName(updatedSupplier.getSupplierName());
                s.setSupplierCompany(updatedSupplier.getSupplierCompany());
                s.setSupplierPhone(updatedSupplier.getSupplierPhone());
                s.setSupplierEmail(updatedSupplier.getSupplierEmail());
                s.setSupplierAddress(updatedSupplier.getSupplierAddress());
                break;
            }
        }
        TextFileManager.saveSuppliers(suppliers);
        TextFileManager.logActivity("Updated supplier: " + updatedSupplier.getSupplierName());
    }

    // Delete a supplier by ID
    public void deleteSupplier(String supplierID) {
        List<ASupplier> suppliers = TextFileManager.loadSuppliers();
        suppliers.removeIf(s -> s.getSupplierID().equals(supplierID));
        TextFileManager.saveSuppliers(suppliers);
        TextFileManager.logActivity("Deleted supplier: " + supplierID);
    }

    // Generate a unique supplier ID 
  public String generateSupplierID() {
    List<ASupplier> suppliers = getAllSuppliers(); // Load all existing suppliers
    int maxID = 0;

    for (ASupplier s : suppliers) {
        String id = s.getSupplierID().replace("SUP", ""); // Strip prefix
        try {
            int num = Integer.parseInt(id);
            if (num > maxID) {
                maxID = num;
            }
        } catch (NumberFormatException e) {
            // Skip invalid format
        }
    }

    // Next ID number
    int nextID = maxID + 1;

    // Format to SUP###
    return String.format("SUP%03d", nextID);
}
}
