package Question1;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("=== Stock Management System - Student ID: 27280===\n");

            System.out.print("Enter Entity ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Warehouse Name: ");
            String warehouseName = scanner.nextLine();

            System.out.print("Enter Location: ");
            String location = scanner.nextLine();

            System.out.print("Enter Contact Number (10 digits): ");
            String contactNumber = scanner.nextLine();

            System.out.print("Enter Category Name: ");
            String categoryName = scanner.nextLine();

            System.out.print("Enter Category Code (alphanumeric, min 3 chars): ");
            String categoryCode = scanner.nextLine();

            System.out.print("Enter Supplier Name: ");
            String supplierName = scanner.nextLine();

            System.out.print("Enter Supplier Email: ");
            String supplierEmail = scanner.nextLine();

            System.out.print("Enter Supplier Phone (10 digits): ");
            String supplierPhone = scanner.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = scanner.nextLine();

            System.out.print("Enter Unit Price: ");
            double unitPrice = scanner.nextDouble();

            System.out.print("Enter Stock Limit: ");
            int stockLimit = scanner.nextInt();

            System.out.print("Enter Quantity Available: ");
            int quantityAvailable = scanner.nextInt();

            System.out.print("Enter Reorder Level: ");
            int reorderLevel = scanner.nextInt();

            System.out.print("Enter Purchased Quantity: ");
            int purchasedQuantity = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Purchase Supplier Name: ");
            String purchaseSupplierName = scanner.nextLine();

            System.out.print("Enter Sold Quantity: ");
            int soldQuantity = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Customer Name: ");
            String customerName = scanner.nextLine();

            System.out.print("Enter Total Items: ");
            int totalItems = scanner.nextInt();

            System.out.print("Enter Stock Value: ");
            double stockValue = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Remarks: ");
            String remarks = scanner.nextLine();

            LocalDate today = LocalDate.now();

            StockReport report = new StockReport(
                    id, today, today,
                    warehouseName, location, contactNumber,
                    categoryName, categoryCode,
                    supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit,
                    quantityAvailable, reorderLevel,
                    today, purchasedQuantity, purchaseSupplierName,
                    today, soldQuantity, customerName,
                    totalItems, stockValue,
                    today, remarks
            );

            report.generateReport();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + " - Student ID: 27280");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage() + " - Student ID: 27280");
        } finally {
            scanner.close();
        }
    }
}