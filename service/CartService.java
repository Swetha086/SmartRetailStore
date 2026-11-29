
package service;

import java.util.Scanner;
import dao.CustomerDAO;
import model.Customer;

import dao.ProductDAO;
import model.Product;
import model.ShoppingCart;

public class CartService {

  private CustomerDAO customerDAO;
private Integer selectedCustomerId;

    private ShoppingCart cart;
    private ProductDAO productDAO;
    private Scanner sc;


    public CartService(Scanner sc) {
        this.cart = new ShoppingCart();
        this.productDAO = new ProductDAO();
        this.customerDAO = new CustomerDAO();
this.selectedCustomerId = null;
        this.sc = sc;
    }

    public void addToCart() {

        System.out.print("Enter Product ID: ");
        int productId = sc.nextInt();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        Product product = productDAO.getProductById(productId);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        if (product.getStockQuantity() < quantity) {
            System.out.println("Insufficient stock!");
            System.out.println("Available Stock: " + product.getStockQuantity());
            return;
        }

        cart.addItem(product, quantity);
    }

    public void viewCart() {
        cart.viewCart();
    }

    public void removeFromCart() {

        System.out.print("Enter Product ID to remove: ");
        int productId = sc.nextInt();
        sc.nextLine();

        cart.removeItem(productId);
    }

    public void clearCart() {
        cart.clearCart();
        System.out.println("Shopping cart cleared!");
    }

    public ShoppingCart getCart() {
        return cart;
    }

public void displayAvailableProducts() {

    System.out.println("\n========== AVAILABLE PRODUCTS ==========");

    for (Product product : productDAO.getAllProducts()) {

        if (product.getStockQuantity() > 0) {
            System.out.println(product);
        }
    }
}

public void updateCartQuantity() {

    System.out.print("Enter Product ID: ");
    int productId = sc.nextInt();

    System.out.print("Enter New Quantity: ");
    int quantity = sc.nextInt();

    if (quantity <= 0) {
        System.out.println("Quantity must be greater than zero!");
        return;
    }

    for (model.CartItem item : cart.getCartItems()) {

        if (item.getProduct().getProductId() == productId) {

            Product product = productDAO.getProductById(productId);

            if (product == null || quantity > product.getStockQuantity()) {
                System.out.println("Insufficient stock!");
                return;
            }

            item.setQuantity(quantity);
            System.out.println("Cart quantity updated successfully!");
            return;
        }
    }

    System.out.println("Product not found in cart!");
}
public void selectCustomer() {

    System.out.print("Enter Customer ID: ");
    int customerId = sc.nextInt();
    sc.nextLine();

    Customer customer = customerDAO.getCustomerById(customerId);

    if (customer == null) {
        System.out.println("Customer not found!");
        return;
    }

    selectedCustomerId = customerId;

    System.out.println("Customer selected successfully!");
    System.out.println(customer);
}

public Integer getSelectedCustomerId() {
    return selectedCustomerId;
}

}
