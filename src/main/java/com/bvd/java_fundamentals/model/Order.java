package com.bvd.java_fundamentals.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class Order {
    String orderId;
    String customerId;
    LocalDate orderDate;
    String productName;
    String category;
    BigDecimal price;
    BigDecimal unitPrice;
    Integer quantity;

    public Order(String orderId, String customerId, LocalDate orderDate, String productName, String category, BigDecimal unitPrice, Integer quantity) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Order(orderId=%s, customerId=%s, orderDate=%s, productName=%s, category=%s, unitPrice=%s, quantity=%s)"
                .formatted(orderId, customerId, orderDate, productName, category, unitPrice, quantity);
    }

}

