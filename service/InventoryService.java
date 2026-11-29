
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

import java.util.TreeMap;
import interfaces.InventoryOperations;

import dao.ProductDAO;
import model.Product;
import util.DBConnection;

public class InventoryService implements InventoryOperations {

    private ProductDAO productDAO;

    public InventoryService() {
        this.productDAO = new ProductDAO();
    }

    // Display all available stock

    public void viewInventory() {

        List<Product> products = productDAO.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No inventory records found!");
            return;
        }

        System.out.println("\n========== INVENTORY ==========");

        for (Product product : products) {

            System.out.println(
                "Product ID: " + product.getProductId() +
                " | Name: " + product.getProductName() +
                " | Stock: " + product.getStockQuantity()
            );
        }
    }

    // Add stock to an existing product

    public void addStock(int productId, int quantity) {

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        Product product = productDAO.getProductById(productId);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        String updateSQL =
            "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?";

        String historySQL =
            "INSERT INTO stock_history (product_id, change_type, quantity) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement updatePS = con.prepareStatement(updateSQL);
                 PreparedStatement historyPS = con.prepareStatement(historySQL)) {

                updatePS.setInt(1, quantity);
                updatePS.setInt(2, productId);

                if (updatePS.executeUpdate() != 1) {
                    throw new SQLException("Stock update failed!");
                }

                historyPS.setInt(1, productId);
                historyPS.setString(2, "STOCK_IN");
                historyPS.setInt(3, quantity);

                historyPS.executeUpdate();

                con.commit();

                System.out.println("Stock added successfully!");
                System.out.println("Product: " + product.getProductName());
                System.out.println("Quantity Added: " + quantity);

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Stock update failed: " + e.getMessage());
                System.out.println("Transaction rolled back!");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // Display low-stock products

    public void displayLowStock() {

        List<Product> products = productDAO.getAllProducts();

        System.out.println("\n========== LOW STOCK PRODUCTS ==========");

        boolean found = false;

        for (Product product : products) {

            if (product.getStockQuantity() < 10) {

                System.out.println(
                    product.getProductName() +
                    " | Available Stock: " +
                    product.getStockQuantity()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products!");
        }
    }

    // Store stock details using HashMap

    public void displayStockUsingHashMap() {

        List<Product> products = productDAO.getAllProducts();

        HashMap<Integer, Integer> stockMap = new HashMap<>();

        for (Product product : products) {
            stockMap.put(
                product.getProductId(),
                product.getStockQuantity()
            );
        }

        System.out.println("\n========== STOCK USING HASHMAP ==========");
        System.out.println(stockMap);
    }

    // Display stock sorted by Product ID using TreeMap

    public void displayStockUsingTreeMap() {

        List<Product> products = productDAO.getAllProducts();

        TreeMap<Integer, Integer> stockMap = new TreeMap<>();

        for (Product product : products) {
            stockMap.put(
                product.getProductId(),
                product.getStockQuantity()
            );
        }

        System.out.println("\n========== STOCK USING TREEMAP ==========");
        System.out.println(stockMap);
    }

// Search products using category
public void searchProductsByCategory(String category) {

    List<Product> products = productDAO.getProductsByCategory(category);

    System.out.println("\n========== INVENTORY BY CATEGORY ==========");

    if (products.isEmpty()) {
        System.out.println("No products found in this category!");
        return;
    }

    for (Product product : products) {
        System.out.println(
            "Product ID: " + product.getProductId() +
            " | Name: " + product.getProductName() +
            " | Available Stock: " + product.getStockQuantity()
        );
    }
}

}
