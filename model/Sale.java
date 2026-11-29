
package model;

public class Sale {

    private int saleId;
    private int customerId;
    private String saleDate;
    private double totalAmount;
    private String paymentMode;

    public Sale(int saleId, int customerId, String saleDate,
                double totalAmount, String paymentMode) {
        this.saleId = saleId;
        this.customerId = customerId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.paymentMode = paymentMode;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(String saleDate) {
        this.saleDate = saleDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    @Override
    public String toString() {
        return "Sale ID: " + saleId
                + ", Customer ID: " + customerId
                + ", Date: " + saleDate
                + ", Total Amount: " + totalAmount
                + ", Payment Mode: " + paymentMode;
    }
}
