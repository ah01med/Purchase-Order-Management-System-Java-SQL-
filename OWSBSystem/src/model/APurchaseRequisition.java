package model;

public class APurchaseRequisition {
    private String prID;
    private String itemID;
    private int quantity;
    private String requestDate;
    private String salesManagerID;

  
    private String itemName;
    private String supplierID;
    private String supplierCompany;
    private String supplierEmail;
    private String submissionDate;
    private String status;

    // Constructor 
    public APurchaseRequisition(String prID, String itemID, int quantity, String requestDate, String salesManagerID) {
        this.prID = prID;
        this.itemID = itemID;
        this.quantity = quantity;
        this.requestDate = requestDate;
        this.salesManagerID = salesManagerID;
    }

    // Overloaded constructor 
    public APurchaseRequisition(String prID, String salesManagerID, String itemID, String itemName, int quantity,
                               String requestDate, String supplierID, String supplierCompany, String supplierEmail,
                               String submissionDate, String status) {
        this.prID = prID;
        this.salesManagerID = salesManagerID;
        this.itemID = itemID;
        this.itemName = itemName;
        this.quantity = quantity;
        this.requestDate = requestDate;
        this.supplierID = supplierID;
        this.supplierCompany = supplierCompany;
        this.supplierEmail = supplierEmail;
        this.submissionDate = submissionDate;
        this.status = status;
    }

    // Getters
    public String getPrID() { return prID; }
    public String getItemID() { return itemID; }
    public int getQuantity() { return quantity; }
    public String getRequestDate() { return requestDate; }
    public String getSalesManagerID() { return salesManagerID; }
    public String getItemName() { return itemName; }
    public String getSupplierID() { return supplierID; }
    public String getSupplierCompany() { return supplierCompany; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getSubmissionDate() { return submissionDate; }
    public String getStatus() { return status; }

    // Setters
    public void setItemID(String itemID) { this.itemID = itemID; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setRequestDate(String requestDate) { this.requestDate = requestDate; }
    public void setSalesManagerID(String salesManagerID) { this.salesManagerID = salesManagerID; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setSupplierID(String supplierID) { this.supplierID = supplierID; }
    public void setSupplierCompany(String supplierCompany) { this.supplierCompany = supplierCompany; }
    public void setSupplierEmail(String supplierEmail) { this.supplierEmail = supplierEmail; }
    public void setSubmissionDate(String submissionDate) { this.submissionDate = submissionDate; }
    public void setStatus(String status) { this.status = status; }
}
