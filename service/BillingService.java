
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import model.CartItem;
import model.Product;
import model.ShoppingCart;
import payment.Payment;
import payment.CashPayment;
import payment.UpiPayment;
import payment.CardPayment;
import util.DBConnection;

public class BillingService {

    private Scanner sc;
    private CartService cartService;

    public BillingService(Scanner sc, CartService cartService) {
        this.sc = sc;
        this.cartService = cartService;
    }

    public void generateBill() {

        ShoppingCart cart = cartService.getCart();

        if (cart.isEmpty()) {
            System.out.println("Shopping cart is empty!");
            return;
        }

        Integer selectedId = cartService.getSelectedCustomerId();

        if (selectedId == null) {
            System.out.println("Please select a customer from the Shopping Cart first!");
            return;
        }

        int customerId = selectedId;

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Step 1: Verify customer

                String customerSQL =
                    "SELECT customer_id FROM customers WHERE customer_id = ?";

                try (PreparedStatement ps = con.prepareStatement(customerSQL)) {

                    ps.setInt(1, customerId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            System.out.println("Customer not found!");
                            return;
                        }
                    }
                }

                // Step 2: Verify stock and get current prices

                Map<Integer, Double> currentPrices = new HashMap<>();
                double totalAmount = 0;

                String stockSQL =
                    "SELECT price, stock_quantity FROM products WHERE product_id = ? FOR UPDATE";

                for (CartItem item : cart.getCartItems()) {

                    Product product = item.getProduct();

                    try (PreparedStatement ps = con.prepareStatement(stockSQL)) {

                        ps.setInt(1, product.getProductId());

                        try (ResultSet rs = ps.executeQuery()) {

                            if (!rs.next()) {
                                throw new SQLException("Product not found!");
                            }

                            int availableStock = rs.getInt("stock_quantity");
                            double currentPrice = rs.getDouble("price");

                            if (availableStock < item.getQuantity()) {
                                throw new SQLException(
                                    "Insufficient stock for " + product.getProductName()
                                );
                            }

                            currentPrices.put(product.getProductId(), currentPrice);

                            totalAmount += currentPrice * item.getQuantity();
                        }
                    }
                }

                // Step 3: Select payment method

                System.out.println("\n========== PAYMENT OPTIONS ==========");
                System.out.println("1. Cash Payment");
                System.out.println("2. UPI Payment");
                System.out.println("3. Card Payment");

                System.out.print("Choose Payment Method: ");
                int choice = sc.nextInt();
                sc.nextLine();

                Payment payment = null;

                switch (choice) {

                    case 1:
                        payment = new CashPayment();
                        break;

                    case 2:
                        payment = new UpiPayment(sc);
                        break;

                    case 3:
                        payment = new CardPayment(sc);
                        break;

                    default:
                        System.out.println("Invalid payment option!");
                        con.rollback();
                        return;
                }

                // Step 4: Process payment

                if (!payment.processPayment(totalAmount)) {
                    con.rollback();
                    System.out.println("Payment failed! Sale cancelled.");
                    return;
                }

                // Step 5: Insert sale record

                String saleSQL =
                    "INSERT INTO sales (customer_id, total_amount, payment_mode) VALUES (?, ?, ?)";

                int saleId;

                try (PreparedStatement ps = con.prepareStatement(
                        saleSQL, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, customerId);
                    ps.setDouble(2, totalAmount);
                    ps.setString(3, payment.getPaymentMode());

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException("Unable to generate Sale ID!");
                        }

                        saleId = rs.getInt(1);
                    }
                }

                // Step 6: Insert sale items

                String itemSQL =
                    "INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES (?, ?, ?, ?, ?)";

                for (CartItem item : cart.getCartItems()) {

                    int productId = item.getProduct().getProductId();
                    int quantity = item.getQuantity();
                    double price = currentPrices.get(productId);
                    double subtotal = price * quantity;

                    try (PreparedStatement ps = con.prepareStatement(itemSQL)) {

                        ps.setInt(1, saleId);
                        ps.setInt(2, productId);
                        ps.setInt(3, quantity);
                        ps.setDouble(4, price);
                        ps.setDouble(5, subtotal);

                        ps.executeUpdate();
                    }
                }

                // Step 7: Update product stock

                String updateStockSQL =
                    "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ? AND stock_quantity >= ?";

                for (CartItem item : cart.getCartItems()) {

                    try (PreparedStatement ps = con.prepareStatement(updateStockSQL)) {

                        int quantity = item.getQuantity();
                        int productId = item.getProduct().getProductId();

                        ps.setInt(1, quantity);
                        ps.setInt(2, productId);
                        ps.setInt(3, quantity);

                        if (ps.executeUpdate() != 1) {
                            throw new SQLException("Stock update failed!");
                        }
                    }
                }

                // Step 8: Insert stock history

                String historySQL =
                    "INSERT INTO stock_history (product_id, change_type, quantity) VALUES (?, ?, ?)";

                for (CartItem item : cart.getCartItems()) {

                    try (PreparedStatement ps = con.prepareStatement(historySQL)) {

                        ps.setInt(1, item.getProduct().getProductId());
                        ps.setString(2, "SALE");
                        ps.setInt(3, item.getQuantity());

                        ps.executeUpdate();
                    }
                }

                // Step 9: Commit transaction

                con.commit();

                System.out.println("\n========== BILL GENERATED ==========");
                System.out.println("Sale ID: " + saleId);
                System.out.println("Customer ID: " + customerId);

                for (CartItem item : cart.getCartItems()) {

                    int productId = item.getProduct().getProductId();
                    double price = currentPrices.get(productId);
                    double subtotal = price * item.getQuantity();

                    System.out.println(
                        item.getProduct().getProductName() +
                        " | Quantity: " + item.getQuantity() +
                        " | Price: Rs. " + price +
                        " | Subtotal: Rs. " + subtotal
                    );
                }

                System.out.println("------------------------------------");
                System.out.println("Total Amount: Rs. " + totalAmount);
                System.out.println("Payment Mode: " + payment.getPaymentMode());
                System.out.println("Sale completed successfully!");

                cart.clearCart();

            } catch (SQLException | RuntimeException e) {

                con.rollback();

                System.out.println("Billing failed: " + e.getMessage());
                System.out.println("Transaction rolled back!");

            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}
