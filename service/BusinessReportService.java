
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.Sale;
import util.DBConnection;

public class BusinessReportService {

    // 1. Total Inventory Report
    public void displayTotalInventory() {

        String sql = "SELECT product_id, product_name, stock_quantity "
                   + "FROM products ORDER BY product_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== TOTAL INVENTORY ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Available Stock : " + rs.getInt("stock_quantity"));
                System.out.println("--------------------------------------");
            }

            if (!found) {
                System.out.println("No Products Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying inventory: " + e.getMessage());
        }
    }

    // 2. Low Stock Report
    public void displayLowStockReport() {

        String sql = "SELECT product_id, product_name, stock_quantity "
                   + "FROM products "
                   + "WHERE stock_quantity < 10 "
                   + "ORDER BY stock_quantity ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== LOW STOCK REPORT ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID      : " + rs.getInt("product_id"));
                System.out.println("Product Name    : " + rs.getString("product_name"));
                System.out.println("Available Stock : " + rs.getInt("stock_quantity"));
                System.out.println("--------------------------------------");
            }

            if (!found) {
                System.out.println("No Low Stock Products Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying low stock report: " + e.getMessage());
        }
    }

    // 3. Category Report - Unique Categories Using HashSet
    public void displayUniqueCategories() {

        String sql = "SELECT category FROM products";

        HashSet<String> categories = new HashSet<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categories.add(rs.getString("category"));
            }

            System.out.println("\n========== UNIQUE PRODUCT CATEGORIES ==========");

            if (categories.isEmpty()) {
                System.out.println("No Categories Found!");
                return;
            }

            for (String category : categories) {
                System.out.println(category);
            }

            System.out.println("Total Unique Categories: " + categories.size());

        } catch (SQLException e) {
            System.out.println("Error displaying categories: " + e.getMessage());
        }
    }

    // 4. Revenue Report
    public void displayTotalRevenue() {

        String sql = "SELECT SUM(total_amount) AS revenue FROM sales";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                double revenue = rs.getDouble("revenue");

                System.out.println("\n========== TOTAL SALES REVENUE ==========");
                System.out.println("Total Revenue: Rs. " + revenue);
            }

        } catch (SQLException e) {
            System.out.println("Error calculating revenue: " + e.getMessage());
        }
    }

    // 5. Product Sales Report
    public void displayProductSales() {

        String sql = "SELECT si.product_id, p.product_name, "
                   + "SUM(si.quantity) AS total_sold "
                   + "FROM sale_items si "
                   + "JOIN products p ON si.product_id = p.product_id "
                   + "GROUP BY si.product_id, p.product_name "
                   + "ORDER BY si.product_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== PRODUCT SALES REPORT ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Quantity Sold: " + rs.getInt("total_sold"));
                System.out.println("-------------------------------------------");
            }

            if (!found) {
                System.out.println("No Product Sales Records Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying product sales: " + e.getMessage());
        }
    }

    // 6. Customer Report - Purchase History
    public void displayCustomerReport() {

        String sql = "SELECT c.customer_id, c.customer_name, "
                   + "s.sale_id, s.sale_date, s.total_amount, s.payment_mode "
                   + "FROM customers c "
                   + "JOIN sales s ON c.customer_id = s.customer_id "
                   + "ORDER BY c.customer_id, s.sale_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== CUSTOMER PURCHASE HISTORY ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Customer ID   : " + rs.getInt("customer_id"));
                System.out.println("Customer Name : " + rs.getString("customer_name"));
                System.out.println("Sale ID       : " + rs.getInt("sale_id"));
                System.out.println("Sale Date     : " + rs.getDate("sale_date"));
                System.out.println("Total Amount  : Rs. " + rs.getDouble("total_amount"));
                System.out.println("Payment Mode  : " + rs.getString("payment_mode"));
                System.out.println("-----------------------------------------------");
            }

            if (!found) {
                System.out.println("No Customer Purchase Records Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying customer report: " + e.getMessage());
        }
    }

    // 7. Payment Report - Cash, UPI and Card Totals
    public void displaySalesByPaymentMode() {

        String sql = "SELECT payment_mode, COUNT(*) AS total_sales, "
                   + "SUM(total_amount) AS total_amount "
                   + "FROM sales "
                   + "GROUP BY payment_mode";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== SALES BY PAYMENT MODE ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Payment Mode : " + rs.getString("payment_mode"));
                System.out.println("Total Sales  : " + rs.getInt("total_sales"));
                System.out.println("Total Amount : Rs. " + rs.getDouble("total_amount"));
                System.out.println("--------------------------------------------");
            }

            if (!found) {
                System.out.println("No payment data available.");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying payment reports: " + e.getMessage());
        }
    }

    // 8. Best Sellers - Using HashMap and ArrayList
    public void displayBestSellingProducts() {

        String sql = "SELECT si.product_id, p.product_name, si.quantity "
                   + "FROM sale_items si "
                   + "JOIN products p ON si.product_id = p.product_id";

        HashMap<Integer, Integer> salesMap = new HashMap<>();
        HashMap<Integer, String> productNames = new HashMap<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int productId = rs.getInt("product_id");
                String productName = rs.getString("product_name");
                int quantity = rs.getInt("quantity");

                salesMap.put(productId,
                        salesMap.getOrDefault(productId, 0) + quantity);

                productNames.put(productId, productName);
            }

            if (salesMap.isEmpty()) {
                System.out.println("No Sales Records Found!");
                return;
            }

            List<Map.Entry<Integer, Integer>> sortedSales =
                    new ArrayList<>(salesMap.entrySet());

            sortedSales.sort((a, b) ->
                    Integer.compare(b.getValue(), a.getValue()));

            System.out.println("\n========== BEST SELLING PRODUCTS ==========");

            for (Map.Entry<Integer, Integer> entry : sortedSales) {

                int productId = entry.getKey();
                int totalSold = entry.getValue();

                System.out.println("Product ID: " + productId);
                System.out.println("Product Name: " + productNames.get(productId));
                System.out.println("Total Sold: " + totalSold);
                System.out.println("----------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying best-selling products!");
            e.printStackTrace();
        }
    }

    // 9. Recent Transactions - Using LinkedHashMap
    public void displayRecentTransactions() {

        String sql = "SELECT * FROM sales ORDER BY sale_date DESC, sale_id DESC";

        LinkedHashMap<Integer, Sale> recentSales = new LinkedHashMap<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Sale sale = new Sale(
                    rs.getInt("sale_id"),
                    rs.getInt("customer_id"),
                    rs.getString("sale_date"),
                    rs.getDouble("total_amount"),
                    rs.getString("payment_mode")
                );

                recentSales.put(sale.getSaleId(), sale);
            }

            System.out.println("\n========== RECENT TRANSACTIONS ==========");

            if (recentSales.isEmpty()) {
                System.out.println("No Recent Transactions Found!");
                return;
            }

            for (Map.Entry<Integer, Sale> entry : recentSales.entrySet()) {
                System.out.println(entry.getValue());
                System.out.println("-----------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying recent transactions: " + e.getMessage());
        }
    }

    // 10. Stock History Report
    public void displayStockHistory() {

        String sql = "SELECT sh.history_id, sh.product_id, p.product_name, "
                   + "sh.change_type, sh.quantity, sh.change_date "
                   + "FROM stock_history sh "
                   + "JOIN products p ON sh.product_id = p.product_id "
                   + "ORDER BY sh.change_date DESC, sh.history_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== STOCK HISTORY REPORT ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("History ID   : " + rs.getInt("history_id"));
                System.out.println("Product ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Change Type  : " + rs.getString("change_type"));
                System.out.println("Quantity     : " + rs.getInt("quantity"));
                System.out.println("Change Date  : " + rs.getString("change_date"));
                System.out.println("-------------------------------------------");
            }

            if (!found) {
                System.out.println("No Stock History Records Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying stock history: " + e.getMessage());
        }
    }
}
