/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package manager.ADMIN;

import model.APurchaseOrder;
import utils.TextFileManager;
import java.util.List;

/**
 *
 * @author User
 */
public class PurchaseOrderManager {

    // Add a new Purchase Order
    public void addPO(APurchaseOrder po) {
        List<APurchaseOrder> pos = TextFileManager.loadPOs();
        pos.add(po);
        TextFileManager.savePOs(pos); 
    }

    // Edit an existing Purchase Order
    public void editPO(APurchaseOrder updatedPO) {
        List<APurchaseOrder> pos = TextFileManager.loadPOs();
        for (APurchaseOrder po : pos) {
            if (po.getPoID().equals(updatedPO.getPoID())) {
                po.setPrID(updatedPO.getPrID());
                po.setItemID(updatedPO.getItemID());
                po.setQuantity(updatedPO.getQuantity());
                po.setSupplierID(updatedPO.getSupplierID());
                po.setSupplierName(updatedPO.getSupplierName());
                po.setRequestDate(updatedPO.getRequestDate());
                po.setOrderDate(updatedPO.getOrderDate());
                po.setPmApproved(updatedPO.getPmApproved());
                po.setFmApproved(updatedPO.getFmApproved());
                po.setPaymentStatus(updatedPO.getPaymentStatus());
                po.setTotalPrice(updatedPO.getTotalPrice());
                break;
            }
        }
        TextFileManager.savePOs(pos);
    }

    // Delete a Purchase Order by ID
    public void deletePO(String poID) {
        List<APurchaseOrder> pos = TextFileManager.loadPOs();
        pos.removeIf(po -> po.getPoID().equals(poID));
        TextFileManager.savePOs(pos);  // Save the updated list
    }
}
