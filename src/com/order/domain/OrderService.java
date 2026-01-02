package com.order.domain;

import com.order.exception.InvalidOrderStateException;
import com.order.exception.OrderNotFoundException;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class OrderService {
    private final Queue<Order> pendingOrdersQueue;
    private final Map<String, Order> orders;
    private final Queue<Order> shippedOrdersQueue;

    public OrderService() {
        pendingOrdersQueue = new LinkedList<>();
        orders = new HashMap<>();
        shippedOrdersQueue = new LinkedList<>();
    }

    public void createOrder(Order order) {
        pendingOrdersQueue.offer(order);
        orders.put(order.getOrderId(), order);
    }

    public Order peekNextOrder() {
        if (pendingOrdersQueue.isEmpty()) {
            return null;
        }
        return pendingOrdersQueue.peek();
    }

    public void processCurrentOrder() {
        Order order = pendingOrdersQueue.poll();
        if (order == null) {
            return;
        }
        if (order.getOrderStatus() != OrderStatus.CREATED) {
            throw new InvalidOrderStateException(
                    order.getOrderId(),
                    order.getOrderStatus(),
                    OrderStatus.PAID
            );
        }
        order.markPaid();
        shippedOrdersQueue.offer(order);
    }

    public void processShipping() {
        Order order = shippedOrdersQueue.poll();
        if (order == null) {
            return;
        }
        if (order.getOrderStatus() == OrderStatus.SHIPPED) {
            return; // Idempotent Retry
        }
        if (order.getOrderStatus() != OrderStatus.PAID) {
            throw new InvalidOrderStateException(
                    order.getOrderId(),
                    order.getOrderStatus(),
                    OrderStatus.SHIPPED
            );
        }
        order.markShipped();
    }

    public void cancelOrder(String orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            throw new OrderNotFoundException(orderId);
        }
        if (order.getOrderStatus() == OrderStatus.CREATED
                || order.getOrderStatus() == OrderStatus.PAID) {
            order.markCancelled();
            return;
        }
        throw new InvalidOrderStateException(
                order.getOrderId(),
                order.getOrderStatus(),
                OrderStatus.CANCELLED
        );
    }

}
