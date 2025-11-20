package model;

public class APurchaseOrder {
    private String poID, prID, itemID, supplierID, supplierName;
    private int quantity;
    private String requestDate, orderDate;
    private String pmApproved, fmApproved, paymentStatus;
    private double totalPrice;

    public APurchaseOrder(String poID, String prID, String itemID, int quantity, String supplierID, String supplierName,
                         String requestDate, String orderDate, String pmApproved, String fmApproved,
                         String paymentStatus, double totalPrice) {
        this.poID = poID;
        this.prID = prID;
        this.itemID = itemID;
        this.quantity = quantity;
        this.supplierID = supplierID;
        this.supplierName = supplierName;
        this.requestDate = requestDate;
        this.orderDate = orderDate;
        this.pmApproved = pmApproved;
        this.fmApproved = fmApproved;
        this.paymentStatus = paymentStatus;
        this.totalPrice = totalPrice;
    }

    // Getters
    public String getPoID() { return poID; }
    public String getPrID() { return prID; }
    public String getItemID() { return itemID; }
    public int getQuantity() { return quantity; }
    public String getSupplierID() { return supplierID; }
    public String getSupplierName() { return supplierName; }
    public String getRequestDate() { return requestDate; }
    public String getOrderDate() { return orderDate; }
    public String getPmApproved() { return pmApproved; }
    public String getFmApproved() { return fmApproved; }
    public String getPaymentStatus() { return paymentStatus; }
    public double getTotalPrice() { return totalPrice; }

    // Setters
    public void setPoID(String poID) { this.poID = poID; }
    public void setPrID(String prID) { this.prID = prID; }
    public void setItemID(String itemID) { this.itemID = itemID; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setSupplierID(String supplierID) { this.supplierID = supplierID; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    public void setRequestDate(String requestDate) { this.requestDate = requestDate; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }
    public void setPmApproved(String pmApproved) { this.pmApproved = pmApproved; }
    public void setFmApproved(String fmApproved) { this.fmApproved = fmApproved; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
}
