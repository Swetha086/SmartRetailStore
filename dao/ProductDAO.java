
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Product;
import util.DBConnection;

public class ProductDAO {

    // 1. Add Product
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getCategory());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getStockQuantity());
            ps.setString(6, product.getSupplier());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding product!");
            e.printStackTrace();
            return false;
        }
    }

    // 2. View All Products
    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Product product = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity"),
                    rs.getString("supplier")
                );

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving products!");
            e.printStackTrace();
        }

        return products;
    }

    // 3. Search Product By ID
    public Product getProductById(int productId) {

        String sql = "SELECT * FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity"),
                        rs.getString("supplier")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching product!");
            e.printStackTrace();
        }

        return null;
    }

    // 4. Update Product
    public boolean updateProduct(Product product) {

        String sql = "UPDATE products SET product_name=?, category=?, price=?, stock_quantity=?, supplier=? WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStockQuantity());
            ps.setString(5, product.getSupplier());
            ps.setInt(6, product.getProductId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating product!");
            e.printStackTrace();
            return false;
        }
    }

    // 5. Delete Product
    public boolean deleteProduct(int productId) {

        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Cannot delete product!");
            System.out.println("It may be referenced in sales records.");
            return false;
        }
    }

    // 6. Search Products By Category
    public List<Product> getProductsByCategory(String category) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products WHERE category = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Product product = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity"),
                        rs.getString("supplier")
                    );

                    products.add(product);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving category products!");
            e.printStackTrace();
        }

        return products;
    }
}
