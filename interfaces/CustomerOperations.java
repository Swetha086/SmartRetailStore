package interfaces;

public interface CustomerOperations {

    void addCustomer();

    void viewCustomers();

    void searchCustomer(int customerId);

    void updateCustomer(int customerId);

    void deleteCustomer(int customerId);
}