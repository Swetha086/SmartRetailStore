
  package service;

  import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeSet;

import java.util.LinkedHashSet;

  import java.util.List;
  import java.util.Scanner;
import java.util.Set;

import dao.ProductDAO;
  import interfaces.ProductOperations;
  import model.Product;

  public class ProductService implements ProductOperations {

        private ProductDAO productDAO = new ProductDAO();
        private LinkedHashSet<Integer> recentlyViewedProductIds = new LinkedHashSet<>();

        private Scanner sc;

    public ProductService(Scanner sc) {
        this.sc = sc;
    }

      // 1. Add Product
      @Override
      public void addProduct() {

          System.out.println("\n========== ADD PRODUCT ==========");

          System.out.print("Enter Product ID: ");
          int id = Integer.parseInt(sc.nextLine());

          if (productDAO.getProductById(id) != null) {
              System.out.println("Product ID already exists!");
              return;
          }

          System.out.print("Enter Product Name: ");
          String name = sc.nextLine();

          System.out.print("Enter Category: ");
          String category = sc.nextLine();

          System.out.print("Enter Price: ");
          double price = Double.parseDouble(sc.nextLine());

          System.out.print("Enter Stock Quantity: ");
          int stock = Integer.parseInt(sc.nextLine());

          System.out.print("Enter Supplier: ");
          String supplier = sc.nextLine();

          if (name.isBlank() || price <= 0 || stock < 0) {
              System.out.println("Invalid product details!");
              return;
          }

          Product product = new Product(
              id, name, category, price, stock, supplier
          );

          boolean result = productDAO.addProduct(product);

          if (result) {
              System.out.println("Product Added Successfully!");
          } else {
              System.out.println("Product Addition Failed!");
          }
      }

      // 2. View All Products
      
      

@Override
public void viewProducts() {

    System.out.println("\n========== ALL PRODUCTS (SORTED BY PRICE) ==========");

    List<Product> products = productDAO.getAllProducts();

    if (products.isEmpty()) {
        System.out.println("No Products Found!");
        return;
    }

    TreeSet<Double> uniquePrices = new TreeSet<>();

    for (Product p : products) {
        uniquePrices.add(p.getPrice());
    }

    for (double price : uniquePrices) {

        for (Product p : products) {

            if (Double.compare(p.getPrice(), price) == 0) {
                System.out.println("----------------------------");
                System.out.println(p);
            }
        }
    }
}


      
      // 3. Search Product
      @Override
      public void searchProduct(int productId) {

          List<Product> products = productDAO.getAllProducts();

          Map<Integer, Product> productMap = new HashMap<>();

          for (Product p : products) {
              productMap.put(p.getProductId(), p);
          }

          Product product = productMap.get(productId);

          if (product != null) {
              System.out.println("\nProduct Found!");
              System.out.println(product);

              recentlyViewedProductIds.add(productId);
          } else {
              System.out.println("Product Not Found!");
          }
      }


      // 4. Update Product
      @Override
      public void updateProduct(int productId) {

          Product oldProduct = productDAO.getProductById(productId);

          if (oldProduct == null) {
              System.out.println("Product Not Found!");
              return;
          }

          System.out.print("Enter New Product Name: ");
          String name = sc.nextLine();

          System.out.print("Enter New Category: ");
          String category = sc.nextLine();

          System.out.print("Enter New Price: ");
          double price = Double.parseDouble(sc.nextLine());

          System.out.print("Enter New Stock Quantity: ");
          int stock = Integer.parseInt(sc.nextLine());

          System.out.print("Enter New Supplier: ");
          String supplier = sc.nextLine();

          if (name.isBlank() || price <= 0 || stock < 0) {
              System.out.println("Invalid Product Details!");
              return;
          }

          Product product = new Product(
              productId, name, category, price, stock, supplier
          );

          boolean result = productDAO.updateProduct(product);

          if (result) {
              System.out.println("Product Updated Successfully!");
          } else {
              System.out.println("Product Update Failed!");
          }
      }

      // 5. Delete Product
      @Override
      public void deleteProduct(int productId) {

          Product product = productDAO.getProductById(productId);

          if (product == null) {
              System.out.println("Product Not Found!");
              return;
          }

          boolean result = productDAO.deleteProduct(productId);

          if (result) {
              System.out.println("Product Deleted Successfully!");
          } else {
              System.out.println("Product Deletion Failed!");
          }
      }
     

// 6. Display Products By Category
public void displayProductsByCategory(String category) {

    List<Product> allProducts = productDAO.getAllProducts();

    Set<String> categories = new HashSet<>();

    for (Product p : allProducts) {
        categories.add(p.getCategory());
    }

    System.out.println("\nAvailable Categories:");

    for (String c : categories) {
        System.out.println(c);
    }

    List<Product> products =
            productDAO.getProductsByCategory(category);

    if (products.isEmpty()) {
        System.out.println("No Products Found!");
        return;
    }

    System.out.println("\nProducts in " + category + ":");

    for (Product p : products) {
        System.out.println("----------------------");
        System.out.println(p);
    }
}


  // 7. Display Low Stock Products
  public void displayLowStockProducts() {

      List<Product> products = productDAO.getAllProducts();

      System.out.println("\n========== LOW STOCK PRODUCTS ==========");

      boolean found = false;

      for (Product p : products) {

          if (p.getStockQuantity() < 10) {
              System.out.println(p);
              found = true;
          }
      }

      if (!found) {
          System.out.println("No Low Stock Products!");
      }
  }

  

  }
