package com.order.exception;

import com.order.domain.Order;
import com.order.domain.OrderStatus;

public class InvalidOrderStateException extends RuntimeException {
    public InvalidOrderStateException(String orderId, OrderStatus current, OrderStatus attempted) {
        super("The order with ID " +  orderId + " cannot move from " + current + " to " + attempted);
    }
}
