package com.order.domain;

import java.util.List;

public class Order {
    private final String orderId;
    private Customer customer;
    private final List<Product> products;
    private OrderStatus orderStatus;

    public Order(String orderId, Customer customer, List<Product> products) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = products;
        this.orderStatus = OrderStatus.CREATED;
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    void markPaid() {
        this.orderStatus = OrderStatus.PAID;
    }

    void markShipped() {
        this.orderStatus = OrderStatus.SHIPPED;
    }

    void markCancelled() {
        this.orderStatus = OrderStatus.CANCELLED;
    }

}
