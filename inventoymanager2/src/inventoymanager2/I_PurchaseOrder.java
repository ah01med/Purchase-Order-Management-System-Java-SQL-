//package inventoymanager2;
//
//public class I_PurchaseOrder {
//    public String poId, prId, itemId, supplierCode, supplierName,
//            deliveryDate, orderDate, pmStatus, fmStatus, paymentStatus;
//    public int quantity;
//    public double total;
//
//    public I_PurchaseOrder(String[] parts) {
//        this.poId = parts[0];         // PO ID
//        this.prId = parts[1];         // PR ID
//        this.itemId = parts[2];       // Item ID
//        this.quantity = Integer.parseInt(parts[3]); // Quantity
//        this.supplierCode = parts[4]; // Supplier Code
//        this.supplierName = parts[5]; // Supplier Name
//        this.deliveryDate = parts[6]; // Delivery Date
//        this.orderDate = parts[7];    // Order Date
//        this.pmStatus = parts[8];     // PM Approval Status
//        this.fmStatus = parts[9];     // FM Approval Status
//        this.paymentStatus = parts[10]; // Payment Status
//        this.total = Double.parseDouble(parts[11]); // Total Price
//    }
//}