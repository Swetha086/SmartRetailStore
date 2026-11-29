
package model;

import java.util.LinkedList;

public class ShoppingCart {

    private LinkedList<CartItem> cartItems;

    public ShoppingCart() {
        cartItems = new LinkedList<>();
    }

    public void addItem(Product product, int quantity) {

        for (CartItem item : cartItems) {

            if (item.getProduct().getProductId() == product.getProductId()) {

                item.setQuantity(item.getQuantity() + quantity);

                System.out.println("Product quantity updated in cart!");
                return;
            }
        }

        CartItem newItem = new CartItem(product, quantity);
        cartItems.add(newItem);

        System.out.println("Product added to cart successfully!");
    }

    public void removeItem(int productId) {

        boolean removed = cartItems.removeIf(
            item -> item.getProduct().getProductId() == productId
        );

        if (removed) {
            System.out.println("Product removed from cart!");
        } else {
            System.out.println("Product not found in cart!");
        }
    }

    public void viewCart() {

        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n========== SHOPPING CART ==========");

        for (CartItem item : cartItems) {
            System.out.println(item);
        }

        System.out.println("-----------------------------------");
        System.out.println("Total Amount: Rs. " + getTotalAmount());
    }

    public double getTotalAmount() {

        double total = 0;

        for (CartItem item : cartItems) {
            total += item.getSubtotal();
        }

        return total;
    }

    public LinkedList<CartItem> getCartItems() {
        return cartItems;
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    public void clearCart() {
        cartItems.clear();
    }
}
