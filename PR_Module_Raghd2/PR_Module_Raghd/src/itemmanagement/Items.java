package itemmanagement;

/**
 * Represents an inventory item with all relevant fields as stored in inventory.txt.
 */
/*Encapsulation*/
public class Items {

    private String itemID;
    private String itemName;
    private double price;
    private String supplierID;
    private String supplierName;
    private String supplierEmail;
    private String date;
    private int quantity;
    private String status;

    // Full constructor
    public Items(String itemID, String itemName, double price, String supplierID, String supplierName,
                 String supplierEmail, String date, int quantity, String status) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.price = price;
        this.supplierID = supplierID;
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.date = date;
        this.quantity = quantity;
        this.status = status;
    }

    // Getters
    public String getItemID() {
        return itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public String getSupplierID() {
        return supplierID;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierEmail() {
        return supplierEmail;
    }

    public String getDate() {
        return date;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setSupplierID(String supplierID) {
        this.supplierID = supplierID;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public void setSupplierEmail(String supplierEmail) {
        this.supplierEmail = supplierEmail;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Optional: Represent as a line for saving to file
    public String toFileString() {
        return itemID + " | " + itemName + " | " + price + " | " +
               supplierID + " | " + supplierName + " | " + supplierEmail + " | " +
               date + " | " + quantity + " | " + status;
    }
}
