
package payment;

public abstract class Payment {

    public abstract boolean processPayment(double amount);

    public abstract String getPaymentMode();
}
