
package model;

public class StockHistory {

    private int historyId;
    private int productId;
    private String changeType;
    private int quantity;
    private String changeDate;

    public StockHistory() {
    }

    public StockHistory(int historyId, int productId, String changeType,
                        int quantity, String changeDate) {
        this.historyId = historyId;
        this.productId = productId;
        this.changeType = changeType;
        this.quantity = quantity;
        this.changeDate = changeDate;
    }

    public int getHistoryId() {
        return historyId;
    }

    public void setHistoryId(int historyId) {
        this.historyId = historyId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getChangeDate() {
        return changeDate;
    }

    public void setChangeDate(String changeDate) {
        this.changeDate = changeDate;
    }
}
