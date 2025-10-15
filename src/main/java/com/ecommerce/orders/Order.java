package com.ecommerce.orders;

import com.ecommerce.products.Product;
import java.util.List;
import java.util.UUID;

public class Order {
    private String orderId;
    private List<Product> items;
    private double totalAmount;
    private OrderStatus status;

    public Order(List<Product> items, double totalAmount) {
        this.orderId = UUID.randomUUID().toString();
        this.items = items;
        this.totalAmount = totalAmount;
        this.status = OrderStatus.CREATED;
    }

    public String getOrderId() {
        return orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}