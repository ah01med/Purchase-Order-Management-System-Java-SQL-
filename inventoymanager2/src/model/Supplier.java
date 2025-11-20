package model;

public class Supplier {
    private String supplierID;
    private String name;
    private String company;
    private String contactNo;
    private String email;
    private String address;

    public Supplier(String supplierID, String name, String company, String contactNo, String email, String address) {
        this.supplierID = supplierID;
        this.name = name;
        this.company = company;
        this.contactNo = contactNo;
        this.email = email;
        this.address = address;
    }

    // Getters
    public String getSupplierID() {
        return supplierID;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }

    public String getContactNo() {
        return contactNo;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getSupplierName() {
        return getName();
    }

    public String getSupplierEmail() {
        return getEmail();
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // For saving to file
    public String toTextFormat() {
        return String.join("|", supplierID, name, company, contactNo, email, address);
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "ID='" + supplierID + '\'' +
                ", Name='" + name + '\'' +
                ", Company='" + company + '\'' +
                ", Contact='" + contactNo + '\'' +
                ", Email='" + email + '\'' +
                ", Address='" + address + '\'' +
                '}';
    }
}
