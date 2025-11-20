package model;

public class Item {
    private String itemID;
    private String itemName;
    private double price;
    private String supplierID;
    private int stockQuantity;

    public Item(String itemID, String itemName, double price, String supplierID, int stockQuantity) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.price = price;
        this.supplierID = supplierID;
        this.stockQuantity = stockQuantity;
    }

    public String getItemID() { return itemID; }
    public String getItemName() { return itemName; }
    public double getPrice() { return price; }
    public String getSupplierID() { return supplierID; }
    public int getStockQuantity() { return stockQuantity; }

    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setPrice(double price) { this.price = price; }
    public void setSupplierID(String supplierID) { this.supplierID = supplierID; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    public String toInventoryLine(String originalLine) {
        // Replace only relevant fields while keeping rest intact
        String[] parts = originalLine.split("\\s*\\|\\s*");
        parts[0] = itemID;
        parts[1] = itemName;
        parts[2] = String.valueOf(price);
        parts[3] = supplierID;
        parts[7] = String.valueOf(stockQuantity);
        return String.join(" | ", parts);
    }
}
