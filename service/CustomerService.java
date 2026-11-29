
package service;

import java.util.List;
import java.util.Scanner;

import dao.CustomerDAO;
import interfaces.CustomerOperations;
import model.Customer;

public class CustomerService implements CustomerOperations {

    private CustomerDAO customerDAO;
    private Scanner sc;

    public CustomerService(Scanner sc) {
        this.customerDAO = new CustomerDAO();
        this.sc = sc;
    }

    @Override
    public void addCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (customerDAO.getCustomerById(id) != null) {
            System.out.println("Customer ID already exists!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        Customer customer = new Customer(id, name, phone, email, city);

        if (customerDAO.addCustomer(customer)) {
            System.out.println("Customer added successfully!");
        } else {
            System.out.println("Failed to add customer.");
        }
    }

    @Override
    public void viewCustomers() {

        List<Customer> customers = customerDAO.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        System.out.println("\n========== CUSTOMER LIST ==========");

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    
@Override
public void searchCustomer(int customerId) {

    System.out.println("\n1. Search by Customer ID");
    System.out.println("2. Search by Phone Number");
    System.out.print("Enter your choice: ");

    int choice = sc.nextInt();
    sc.nextLine();

    Customer customer = null;

    if (choice == 1) {

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        customer = customerDAO.getCustomerById(id);

    } else if (choice == 2) {

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        customer = customerDAO.getCustomerByPhone(phone);

    } else {
        System.out.println("Invalid Choice!");
        return;
    }

    if (customer != null) {
        System.out.println("\nCustomer Found:");
        System.out.println(customer);
    } else {
        System.out.println("Customer not found!");
    }
}


    @Override
    public void updateCustomer(int customerId) {

        Customer existing = customerDAO.getCustomerById(customerId);

        if (existing == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.println("Enter new details:");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        Customer customer = new Customer(
            customerId, name, phone, email, city
        );

        if (customerDAO.updateCustomer(customer)) {
            System.out.println("Customer updated successfully!");
        } else {
            System.out.println("Failed to update customer.");
        }
    }

    @Override
    public void deleteCustomer(int customerId) {

        Customer existing = customerDAO.getCustomerById(customerId);

        if (existing == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.print("Are you sure you want to delete this customer? (yes/no): ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {

            if (customerDAO.deleteCustomer(customerId)) {
                System.out.println("Customer deleted successfully!");
            } else {
                System.out.println("Failed to delete customer.");
            }

        } else {
            System.out.println("Delete cancelled.");
        }
    }


public void displayCustomersByCity() {

    System.out.print("Enter City: ");
    String city = sc.nextLine();

    List<Customer> customers = customerDAO.getCustomersByCity(city);

    if (customers.isEmpty()) {
        System.out.println("No customers found in this city!");
        return;
    }

    System.out.println("\n========== CUSTOMERS BY CITY ==========");

    for (Customer customer : customers) {
        System.out.println(customer);
    }
}

public void displayTotalCustomerCount() {

    int count = customerDAO.getTotalCustomerCount();

    System.out.println("\n========== TOTAL CUSTOMER COUNT ==========");
    System.out.println("Total Customers: " + count);
}

}
