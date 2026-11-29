
package model;

public class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int stockQuantity;
    private String supplier;

    public Product(int productId, String productName,
                   String category, double price,
                   int stockQuantity, String supplier) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.supplier = supplier;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    @Override
    public String toString() {
        return "Product ID: " + productId +
               "\nProduct Name: " + productName +
               "\nCategory: " + category +
               "\nPrice: " + price +
               "\nStock: " + stockQuantity +
               "\nSupplier: " + supplier;
    }
}
