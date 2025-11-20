package PurchaseRequisition1;

public class PurchaseRequisition2 {
    private String prID;
    private String salesManagerID;
    private String itemCode;
    private String itemName;
    private int quantity;
    private String requiredDeliveryDate;
    private String supplierCode;
    private String supplierName;
    private String supplierEmail;
    private String requisitionDate;
    private String status;

    //  Constructor
    public PurchaseRequisition2(String prID, String salesManagerID, String itemCode, String itemName,
                               int quantity, String requiredDeliveryDate, String supplierCode,
                               String supplierName, String supplierEmail, String requisitionDate, String status) {
        this.prID = prID;
        this.salesManagerID = salesManagerID;
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.quantity = quantity;
        this.requiredDeliveryDate = requiredDeliveryDate;
        this.supplierCode = supplierCode;
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.requisitionDate = requisitionDate;
        this.status = status;
    }

    //  Getters
    public String getPrID() {
        return prID;
    }

    public String getSalesManagerID() {
        return salesManagerID;
    }

    public String getItemCode() {
        return itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getRequiredDeliveryDate() {
        return requiredDeliveryDate;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierEmail() {
        return supplierEmail;
    }

    public String getRequisitionDate() {
        return requisitionDate;
    }

    public String getStatus() {
        return status;
    }

    //  Setters
    public void setPrID(String prID) {
        this.prID = prID;
    }

    public void setSalesManagerID(String salesManagerID) {
        this.salesManagerID = salesManagerID;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setRequiredDeliveryDate(String requiredDeliveryDate) {
        this.requiredDeliveryDate = requiredDeliveryDate;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public void setSupplierEmail(String supplierEmail) {
        this.supplierEmail = supplierEmail;
    }

    public void setRequisitionDate(String requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    //  file-saving
    public String toFileString() {
        return prID + "|" + salesManagerID + "|" + itemCode + "|" + itemName + "|" +
               quantity + "|" + requiredDeliveryDate + "|" + supplierCode + "|" +
               supplierName + "|" + supplierEmail + "|" + requisitionDate + "|" + status;
    }
}
