package model;

import java.time.LocalDate;

public class SalesData {
    private String salesID;
    private String itemID;
    private int quantitySold;
    private LocalDate salesDate;

    public SalesData(String salesID, String itemID, int quantitySold, LocalDate salesDate) {
        this.salesID = salesID;
        this.itemID = itemID;
        this.quantitySold = quantitySold;
        this.salesDate = salesDate;
    }

    // Getters
    public String getSalesID() { return salesID; }
    public String getItemID() { return itemID; }
    public int getQuantitySold() { return quantitySold; }
    public LocalDate getSalesDate() { return salesDate; }

    // Setters
    public void setQuantitySold(int quantitySold) { this.quantitySold = quantitySold; }
}