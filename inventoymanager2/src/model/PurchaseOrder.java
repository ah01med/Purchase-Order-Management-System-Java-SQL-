package model;

public class PurchaseOrder {
    private String poID;
    private String prID;
    private String itemID;
    private int quantity;
    private String supplierID;
    private String supplierName;
    private String deliveryDate;
    private String orderDate;
    private String pmStatus;
    private String fmStatus;
    private String paymentStatus;
    private double totalPrice;

    public PurchaseOrder(String poID, String prID, String itemID, int quantity, String supplierID, String supplierName,
                         String deliveryDate, String orderDate, String pmStatus, String fmStatus,
                         String paymentStatus, double totalPrice) {
        this.poID = poID;
        this.prID = prID;
        this.itemID = itemID;
        this.quantity = quantity;
        this.supplierID = supplierID;
        this.supplierName = supplierName;
        this.deliveryDate = deliveryDate;
        this.orderDate = orderDate;
        this.pmStatus = pmStatus;
        this.fmStatus = fmStatus;
        this.paymentStatus = paymentStatus;
        this.totalPrice = totalPrice;
    }

    public String getPoID() { return poID; }
    public String getPrID() { return prID; }
    public String getItemID() { return itemID; }
    public int getQuantity() { return quantity; }
    public String getSupplierID() { return supplierID; }
    public String getSupplierName() { return supplierName; }
    public String getDeliveryDate() { return deliveryDate; }
    public String getOrderDate() { return orderDate; }
    public String getPmStatus() { return pmStatus; }
    public String getFmStatus() { return fmStatus; }
    public String getPaymentStatus() { return paymentStatus; }
    public double getTotalPrice() { return totalPrice; }

    public String toTextFormat() {
        return String.join("|", poID, prID, itemID, String.valueOf(quantity), supplierID, supplierName,
                deliveryDate, orderDate, pmStatus, fmStatus, paymentStatus, String.valueOf(totalPrice));
    }
}
