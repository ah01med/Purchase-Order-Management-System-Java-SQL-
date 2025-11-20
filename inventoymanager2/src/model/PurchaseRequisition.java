package model;

public class PurchaseRequisition {
    private String prID;
    private String requesterID;
    private String itemID;
    private String itemName;
    private int quantity;
    private String deliveryDate;
    private String supplierID;
    private String supplierName;
    private String supplierEmail;
    private String requestDate;
    private String status;

    public PurchaseRequisition(String prID, String requesterID, String itemID, String itemName,
                               int quantity, String deliveryDate, String supplierID, String supplierName,
                               String supplierEmail, String requestDate, String status) {
        this.prID = prID;
        this.requesterID = requesterID;
        this.itemID = itemID;
        this.itemName = itemName;
        this.quantity = quantity;
        this.deliveryDate = deliveryDate;
        this.supplierID = supplierID;
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.requestDate = requestDate;
        this.status = status;
    }

    public String getPrID() { return prID; }
    public String getRequesterID() { return requesterID; }
    public String getItemID() { return itemID; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public String getDeliveryDate() { return deliveryDate; }
    public String getSupplierID() { return supplierID; }
    public String getSupplierName() { return supplierName; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getRequestDate() { return requestDate; }
    public String getStatus() { return status; }

    public String toTextFormat() {
        return String.join("|", prID, requesterID, itemID, itemName, String.valueOf(quantity),
                deliveryDate, supplierID, supplierName, supplierEmail, requestDate, status);
    }
}
