package model;

public class InventoryItem {
    private String itemCode;
    private String itemName;
    private int quantity;
    private String supplierCode;
    private String supplierName;
    private String supplierEmail;
    private String lastUpdated;
    private int minThreshold;
    private String status;
    private String poUpdated;

    public InventoryItem(String itemCode, String itemName, int quantity, String supplierCode, String supplierName,
                         String supplierEmail, String lastUpdated, int minThreshold, String status, String poUpdated) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.quantity = quantity;
        this.supplierCode = supplierCode;
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.lastUpdated = lastUpdated;
        this.minThreshold = minThreshold;
        this.status = status;
        this.poUpdated = poUpdated;
    }

    public String getItemCode() { return itemCode; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public String getSupplierCode() { return supplierCode; }
    public String getSupplierName() { return supplierName; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getLastUpdated() { return lastUpdated; }
    public int getMinThreshold() { return minThreshold; }
    public String getStatus() { return status; }
    public String getPoUpdated() { return poUpdated; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setStatus(String status) { this.status = status; }
    public void setPoUpdated(String poUpdated) { this.poUpdated = poUpdated; }

    public String toTextFormat() {
        return String.join("|", itemCode, itemName, String.valueOf(quantity), supplierCode, supplierName,
                supplierEmail, lastUpdated, String.valueOf(minThreshold), status, poUpdated);
    }
}
