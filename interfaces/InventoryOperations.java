
package interfaces;

public interface InventoryOperations {

    void viewInventory();

    void addStock(int productId, int quantity);

    void displayLowStock();

    void displayStockUsingHashMap();

    void displayStockUsingTreeMap();

    void searchProductsByCategory(String category);
}
