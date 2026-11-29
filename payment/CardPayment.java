
package payment;

import java.util.Scanner;

public class CardPayment extends Payment {

    private Scanner sc;

    public CardPayment(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public boolean processPayment(double amount) {

        System.out.println("Processing Card Payment...");

        System.out.print("Enter last 4 digits of card: ");
        String cardNumber = sc.nextLine();

        if (!cardNumber.matches("\\d{4}")) {
            System.out.println("Invalid card details!");
            return false;
        }

        System.out.println("Card ending with: " + cardNumber);
        System.out.println("Amount Paid: Rs. " + amount);
        System.out.println("Card Payment Successful!");

        return true;
    }

    @Override
    public String getPaymentMode() {
        return "CARD";
    }
}
