package com.model;

public class PurchaseOrder {
    private String poId;
    private String prId;
    private String itemId;
    private int quantity;
    private String supplierId;
    private String supplierName;
    private String requiredDate;
    private String orderDate;
    private String pmApproval;
    private String fmApproval;
    private String paymentStatus;
    private double totalPrice;

    public PurchaseOrder(String poId, String prId, String itemId, int quantity,
                         String supplierId, String supplierName,
                         String requiredDate, String orderDate,
                         String pmApproval, String fmApproval,
                         String paymentStatus, double totalPrice) {
        this.poId = poId;
        this.prId = prId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.requiredDate = requiredDate;
        this.orderDate = orderDate;
        this.pmApproval = pmApproval;
        this.fmApproval = fmApproval;
        this.paymentStatus = paymentStatus;
        this.totalPrice = totalPrice;
    }

    // Getters
    public String getPoId() { return poId; }
    public String getPrId() { return prId; }
    public String getItemId() { return itemId; }
    public int getQuantity() { return quantity; }
    public String getSupplierId() { return supplierId; }
    public String getSupplierName() { return supplierName; }
    public String getRequiredDate() { return requiredDate; }
    public String getOrderDate() { return orderDate; }
    public String getPmApproval() { return pmApproval; }
    public String getFmApproval() { return fmApproval; }
    public String getPaymentStatus() { return paymentStatus; }
    public double getTotalPrice() { return totalPrice; }

    // To text line format for file saving
    public String toLine() {
        return String.join("|",
            poId, prId, itemId, String.valueOf(quantity),
            supplierId, supplierName, requiredDate, orderDate,
            pmApproval, fmApproval, paymentStatus,
            String.valueOf(totalPrice)
        );
    }
}
