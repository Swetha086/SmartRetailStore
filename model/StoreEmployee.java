
package model;

public class StoreEmployee extends User {

    public StoreEmployee(int userId, String userName) {
        super(userId, userName);
    }

    @Override
    public void displayRole() {
        System.out.println("Store Employee can manage shopping carts, billing and inventory.");
    }
}
