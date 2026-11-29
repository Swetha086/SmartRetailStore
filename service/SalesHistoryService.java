
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import interfaces.SalesOperations;

import model.Sale;
import util.DBConnection;

public class SalesHistoryService implements SalesOperations {

    public void viewAllSales() {

        String sql = "SELECT * FROM sales ORDER BY sale_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== SALES HISTORY ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Sale ID      : " + rs.getInt("sale_id"));
                System.out.println("Customer ID  : " + rs.getInt("customer_id"));
                System.out.println("Sale Date    : " + rs.getString("sale_date"));
                System.out.println("Total Amount : " + rs.getDouble("total_amount"));
                System.out.println("Payment Mode : " + rs.getString("payment_mode"));

                System.out.println("-----------------------------------");
            }

            if (!found) {
                System.out.println("No sales records found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing sales: " + e.getMessage());
        }
    }

    public void searchSaleById(int saleId) {

        String sql = "SELECT * FROM sales WHERE sale_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, saleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n========== SALE DETAILS ==========");
                    System.out.println("Sale ID      : " + rs.getInt("sale_id"));
                    System.out.println("Customer ID  : " + rs.getInt("customer_id"));
                    System.out.println("Sale Date    : " + rs.getString("sale_date"));
                    System.out.println("Total Amount : " + rs.getDouble("total_amount"));
                    System.out.println("Payment Mode : " + rs.getString("payment_mode"));

                } else {
                    System.out.println("Sale ID not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching sale: " + e.getMessage());
        }
    }

    public void viewSaleItems(int saleId) {

        String sql = "SELECT si.product_id, p.product_name, si.quantity, "
                   + "si.price, si.subtotal "
                   + "FROM sale_items si "
                   + "JOIN products p ON si.product_id = p.product_id "
                   + "WHERE si.sale_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, saleId);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                System.out.println("\n========== SALE ITEMS ==========");

                while (rs.next()) {

                    found = true;

                    System.out.println("Product ID   : " + rs.getInt("product_id"));
                    System.out.println("Product Name : " + rs.getString("product_name"));
                    System.out.println("Quantity     : " + rs.getInt("quantity"));
                    System.out.println("Price        : " + rs.getDouble("price"));
                    System.out.println("Subtotal     : " + rs.getDouble("subtotal"));

                    System.out.println("--------------------------------");
                }

                if (!found) {
                    System.out.println("No items found for this sale.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error viewing sale items: " + e.getMessage());
        }
    }

    public void displaySalesUsingLinkedHashMap() {

        LinkedHashMap<Integer, Sale> sales = new LinkedHashMap<>();

        String sql = "SELECT * FROM sales ORDER BY sale_id";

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

                sales.put(sale.getSaleId(), sale);
            }

            System.out.println("\n===== SALES USING LINKEDHASHMAP =====");

            if (sales.isEmpty()) {
                System.out.println("No sales records found.");
                return;
            }

            for (Map.Entry<Integer, Sale> entry : sales.entrySet()) {
                System.out.println(entry.getValue());
            }

        } catch (SQLException e) {
            System.out.println("Error displaying sales: " + e.getMessage());
        }
    }

public void displayAverageSalesAmount() {

    String sql = "SELECT AVG(total_amount) AS average_amount FROM sales";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            double average = rs.getDouble("average_amount");

            System.out.println("\n========== AVERAGE SALES AMOUNT ==========");
            System.out.println("Average Sales Amount: Rs. " + average);
        }

    } catch (SQLException e) {
        System.out.println("Error calculating average sales: " + e.getMessage());
    }
}

public void displayHighestValueSale() {

    String sql = "SELECT * FROM sales ORDER BY total_amount DESC LIMIT 1";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("\n========== HIGHEST VALUE SALE ==========");

        if (rs.next()) {

            System.out.println("Sale ID      : " + rs.getInt("sale_id"));
            System.out.println("Customer ID  : " + rs.getInt("customer_id"));
            System.out.println("Sale Date    : " + rs.getString("sale_date"));
            System.out.println("Total Amount : Rs. " + rs.getDouble("total_amount"));
            System.out.println("Payment Mode : " + rs.getString("payment_mode"));

        } else {
            System.out.println("No sales records found!");
        }

    } catch (SQLException e) {
        System.out.println("Error finding highest-value sale: " + e.getMessage());
    }
}

public void displayTransactionCount() {

    String sql = "SELECT COUNT(*) AS total_transactions FROM sales";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            System.out.println("\n========== TOTAL TRANSACTIONS ==========");
            System.out.println("Total Transactions: " + rs.getInt("total_transactions"));
        }

    } catch (SQLException e) {
        System.out.println("Error counting transactions: " + e.getMessage());
    }
}

}
