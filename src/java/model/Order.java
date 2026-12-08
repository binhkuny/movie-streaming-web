package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Order {
    private int id;
    private int accountId;
    private String packageName;
    private Timestamp orderDate;
    private Timestamp expirationDate;
    private BigDecimal amount;
    private String status;
    private String paymentMethod;
    private String orderInfo;

    public Order() {
    }

    public Order(int id, int accountId, String packageName, Timestamp orderDate, Timestamp expirationDate, BigDecimal amount, String status, String paymentMethod, String orderInfo) {
        this.id = id;
        this.accountId = accountId;
        this.packageName = packageName;
        this.orderDate = orderDate;
        this.expirationDate = expirationDate;
        this.amount = amount;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.orderInfo = orderInfo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAccountId() { return accountId; }
    public void setAccountId(int accountId) { this.accountId = accountId; }

    public String getPackageName() { return packageName; }
    public void setPackageName(String packageName) { this.packageName = packageName; }

    public Timestamp getOrderDate() { return orderDate; }
    public void setOrderDate(Timestamp orderDate) { this.orderDate = orderDate; }

    public Timestamp getExpirationDate() { return expirationDate; }
    public void setExpirationDate(Timestamp expirationDate) { this.expirationDate = expirationDate; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getOrderInfo() { return orderInfo; }
    public void setOrderInfo(String orderInfo) { this.orderInfo = orderInfo; }
}
