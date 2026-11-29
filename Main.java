
import java.util.Scanner;
import service.ProductService;
import service.CustomerService;
import service.CartService;
import service.BillingService;
import service.InventoryService;
import service.SalesHistoryService;
import service.BusinessReportService;



public class Main {

    static Scanner sc = new Scanner(System.in);

    static ProductService productService = new ProductService(sc);
    static CustomerService customerService = new CustomerService(sc);
    static CartService cartService = new CartService(sc);
    static BillingService billingService = new BillingService(sc, cartService);
    static InventoryService inventoryService = new InventoryService();
    static SalesHistoryService salesHistoryService = new SalesHistoryService();
    static BusinessReportService businessReportService = new BusinessReportService();
    

    

    public static void main(String[] args) {


        int choice;

        do {

            System.out.println("\n==============================================");
            System.out.println("     SMART RETAIL STORE MANAGEMENT SYSTEM");
            System.out.println("==============================================");

            System.out.println("1. Product Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Shopping Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Inventory Management");
            System.out.println("6. Sales History");
            System.out.println("7. Business Reports");
            System.out.println("8. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    productMenu();
                    break;

                case 2:
                    customerMenu();
                    break;

                case 3:
                    cartMenu();
                    break;

                case 4:
                    billingService.generateBill();
                    break;

                case 5:
                    inventoryMenu();
                    break;

                case 6:
                    salesHistoryMenu();
                    break;

                case 7:
                    businessReportsMenu();
                    break;

                case 8:
                    System.out.println("Thank You for Using Smart Retail Store!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 8);
    }

    public static void productMenu() {

        int choice;

        do {

            System.out.println("\n========== PRODUCT MANAGEMENT ==========");

            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Products by Category");
            System.out.println("7. Display Low Stock Products");
            System.out.println("8. Back to Main Menu");

            System.out.print("\nEnter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    productService.addProduct();
                    break;

                case 2:
                    productService.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());
                    productService.searchProduct(searchId);
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    productService.updateProduct(updateId);
                    break;

                case 5:
                    System.out.print("Enter Product ID: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    productService.deleteProduct(deleteId);
                    break;

                case 6:
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    productService.displayProductsByCategory(category);
                    break;

                case 7:
                    productService.displayLowStockProducts();
                    break;

                case 8:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }

  
public static void customerMenu() {

    int choice;

    do {
        System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
        System.out.println("1. Add Customer");
        System.out.println("2. View All Customers");
        System.out.println("3. Search Customer");
        System.out.println("4. Update Customer");
        System.out.println("5. Delete Customer");
        System.out.println("6. Display Customers By City");
        System.out.println("7. Display Total Customer Count");
        System.out.println("8. Back to Main Menu");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                customerService.addCustomer();
                break;

            case 2:
                customerService.viewCustomers();
                break;

            case 3:
                customerService.searchCustomer(0);
                break;

            case 4:
                System.out.print("Enter Customer ID: ");
                int updateId = sc.nextInt();
                sc.nextLine();
                customerService.updateCustomer(updateId);
                break;

            case 5:
                System.out.print("Enter Customer ID: ");
                int deleteId = sc.nextInt();
                sc.nextLine();
                customerService.deleteCustomer(deleteId);
                break;

            case 6:
                customerService.displayCustomersByCity();
                break;

            case 7:
                customerService.displayTotalCustomerCount();
                break;

            case 8:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid choice! Try again.");
        }

    } while (choice != 8);
}

  
public static void cartMenu() {

    int choice;

    do {
        System.out.println("\n========== SHOPPING CART ==========");
        System.out.println("1. Select Customer");
        System.out.println("2. Display Available Products");
        System.out.println("3. Add Product to Cart");
        System.out.println("4. View Cart");
        System.out.println("5. Update Cart Quantity");
        System.out.println("6. Remove Product from Cart");
        System.out.println("7. Calculate Total");
        System.out.println("8. Checkout");
        System.out.println("9. Back to Main Menu");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                cartService.selectCustomer();
                break;

            case 2:
                cartService.displayAvailableProducts();
                break;

            case 3:
                cartService.addToCart();
                break;

            case 4:
                cartService.viewCart();
                break;

            case 5:
                cartService.updateCartQuantity();
                break;

            case 6:
                cartService.removeFromCart();
                break;

            case 7:
                System.out.println("Total Amount: Rs. " +
                    cartService.getCart().getTotalAmount());
                break;

            case 8:
                billingService.generateBill();
                break;

            case 9:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid choice! Try again.");
        }

    } while (choice != 9);
}


public static void inventoryMenu() {

    int choice;

    do {

        System.out.println("\n========== INVENTORY MANAGEMENT ==========");
        System.out.println("1. View All Inventory");
        System.out.println("2. Add Stock");
        System.out.println("3. Display Low Stock Products");
        System.out.println("4. Display Stock Using HashMap");
        System.out.println("5. Display Stock Using TreeMap");
        System.out.println("6. Search Products By Category");
        System.out.println("7. Display Stock History");
        System.out.println("8. Back to Main Menu");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                inventoryService.viewInventory();
                break;

            case 2:
                System.out.print("Enter Product ID: ");
                int productId = sc.nextInt();

                System.out.print("Enter Quantity to Add: ");
                int quantity = sc.nextInt();
                sc.nextLine();

                inventoryService.addStock(productId, quantity);
                break;

            case 3:
                inventoryService.displayLowStock();
                break;

            case 4:
                inventoryService.displayStockUsingHashMap();
                break;

            case 5:
                inventoryService.displayStockUsingTreeMap();
                break;

            case 6:
                System.out.print("Enter Category: ");
                String category = sc.nextLine();
                inventoryService.searchProductsByCategory(category);
                break;

            case 7:
                businessReportService.displayStockHistory();
                break;

            case 8:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid choice! Try again.");
        }

    } while (choice != 8);
}

  
public static void salesHistoryMenu() {

    int choice;

    do {
        System.out.println("\n========== SALES HISTORY MENU ==========");
        System.out.println("1. View All Sales");
        System.out.println("2. Search Sale By ID");
        System.out.println("3. Customer Purchase History");
        System.out.println("4. View Sale Items");
        System.out.println("5. Sales By Payment Mode");
        System.out.println("6. Display Total Revenue");
        System.out.println("7. Display Average Sales Amount");
        System.out.println("8. Display Highest Value Sale");
        System.out.println("9. Display Total Transactions");
        System.out.println("10. Display Recent Sales");
        System.out.println("11. Back To Main Menu");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                salesHistoryService.viewAllSales();
                break;

            case 2:
                System.out.print("Enter Sale ID: ");
                int saleId = sc.nextInt();
                sc.nextLine();
                salesHistoryService.searchSaleById(saleId);
                break;

            case 3:
                businessReportService.displayCustomerReport();
                break;

            case 4:
                System.out.print("Enter Sale ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                salesHistoryService.viewSaleItems(id);
                break;

            case 5:
                businessReportService.displaySalesByPaymentMode();
                break;

            case 6:
                businessReportService.displayTotalRevenue();
                break;

            case 7:
                salesHistoryService.displayAverageSalesAmount();
                break;

            case 8:
                salesHistoryService.displayHighestValueSale();
                break;

            case 9:
                salesHistoryService.displayTransactionCount();
                break;

            case 10:
                businessReportService.displayRecentTransactions();
                break;

            case 11:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid Choice! Try Again.");
        }

    } while (choice != 11);
}



public static void businessReportsMenu() {

    int choice;

    do {
        System.out.println("\n========== BUSINESS REPORTS MENU ==========");
        System.out.println("1. Total Inventory");
        System.out.println("2. Low Stock Report");
        System.out.println("3. Category Report");
        System.out.println("4. Revenue Report");
        System.out.println("5. Product Sales");
        System.out.println("6. Customer Report");
        System.out.println("7. Payment Report");
        System.out.println("8. Best Sellers");
        System.out.println("9. Recent Transactions");
        System.out.println("10. Stock History");
        System.out.println("11. Back To Main Menu");

        System.out.print("Enter your choice: ");

        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                businessReportService.displayTotalInventory();
                break;

            case 2:
                businessReportService.displayLowStockReport();
                break;

            case 3:
                businessReportService.displayUniqueCategories();
                break;

            case 4:
                businessReportService.displayTotalRevenue();
                break;

            case 5:
                businessReportService.displayProductSales();
                break;

            case 6:
                businessReportService.displayCustomerReport();
                break;

            case 7:
                businessReportService.displaySalesByPaymentMode();
                break;

            case 8:
                businessReportService.displayBestSellingProducts();
                break;

            case 9:
                businessReportService.displayRecentTransactions();
                break;

            case 10:
                businessReportService.displayStockHistory();
                break;

            case 11:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid Choice! Try Again.");
        }

    } while (choice != 11);
}

}
