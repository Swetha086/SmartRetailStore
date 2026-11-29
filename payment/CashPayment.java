
package payment;

public class CashPayment extends Payment {

    @Override
    public boolean processPayment(double amount) {

        System.out.println("Processing Cash Payment...");
        System.out.println("Amount Paid: Rs. " + amount);
        System.out.println("Cash Payment Successful!");

        return true;
    }

    @Override
    public String getPaymentMode() {
        return "CASH";
    }
}
