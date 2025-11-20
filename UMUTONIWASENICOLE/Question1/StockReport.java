package Question1;
import java.time.LocalDate;

public final class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                       LocalDate saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       LocalDate reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName, totalItems, stockValue);
        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void generateReport() {
        System.out.println("\n========================================");
        System.out.println("      STOCK MANAGEMENT REPORT - 27280");
        System.out.println("========================================");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Warehouse: " + getWarehouseName() + " (" + getLocation() + ")");
        System.out.println("Contact: " + getContactNumber());
        System.out.println("----------------------------------------");
        System.out.println("Category: " + getCategoryName() + " [" + getCategoryCode() + "]");
        System.out.println("Supplier: " + getSupplierName());
        System.out.println("Supplier Email: " + getSupplierEmail());
        System.out.println("Supplier Phone: " + getSupplierPhone());
        System.out.println("----------------------------------------");
        System.out.println("Product: " + getProductName());
        System.out.println("Unit Price: RWF " + getUnitPrice());
        System.out.println("Stock Limit: " + getStockLimit());
        System.out.println("Quantity Available: " + getQuantityAvailable());
        System.out.println("Reorder Level: " + getReorderLevel());
        System.out.println("----------------------------------------");
        System.out.println("Purchase Date: " + getPurchaseDate());
        System.out.println("Purchased Quantity: " + getPurchasedQuantity());
        System.out.println("Purchase Supplier: " + getPurchaseSupplierName());
        System.out.println("----------------------------------------");
        System.out.println("Sale Date: " + getSaleDate());
        System.out.println("Sold Quantity: " + getSoldQuantity());
        System.out.println("Customer: " + getCustomerName());
        System.out.println("----------------------------------------");
        System.out.println("Total Items in Inventory: " + getTotalItems());
        System.out.println("Total Stock Value: RWF " + getStockValue());
        System.out.println("----------------------------------------");
        System.out.println("Remarks: " + remarks);
        System.out.println("Student ID: 27280");
        System.out.println("========================================\n");
    }
}