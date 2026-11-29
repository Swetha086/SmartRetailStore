
package payment;

import java.util.Scanner;

public class UpiPayment extends Payment {

    private Scanner sc;

    public UpiPayment(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public boolean processPayment(double amount) {

        System.out.println("Processing UPI Payment...");

        System.out.print("Enter UPI ID: ");
        String upiId = sc.nextLine();

        if (upiId.isEmpty() || !upiId.contains("@")) {
            System.out.println("Invalid UPI ID!");
            return false;
        }

        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount Paid: Rs. " + amount);
        System.out.println("UPI Payment Successful!");

        return true;
    }

    @Override
    public String getPaymentMode() {
        return "UPI";
    }
}
