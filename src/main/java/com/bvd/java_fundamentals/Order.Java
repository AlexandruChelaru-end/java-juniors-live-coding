package com.bvd.java_fundamentals.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Order{
    private final String orderId;
    private final String customerID;
    private final LocalDate orderDate;
    private final String productName;
    private final String category;
    private final BigDecimal unitPrice;
    private final int quantity;
    public Order(String orderId, String customerId, LocalDate orderDate, String productName, String category, BigDecimal unitPrice, int quantity) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal revenue() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return "Order(orderId=" + orderId +
                ", customerId=" + customerId +
                ", orderDate=" + orderDate +
                ", productName=" + productName +
                ", category=" + category +
                ", unitPrice=" + unitPrice +
                ", quantity=" + quantity + ")";
    }
}
}
