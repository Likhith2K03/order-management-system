package com.order;

import com.order.domain.Customer;
import com.order.domain.Order;
import com.order.domain.OrderService;
import com.order.domain.Product;

import java.util.List;

public class OrderApplication {

    public static void main(String[] args) {
        OrderService service = new OrderService();
        Customer customer = new Customer("C1", "Likhith");
        Product p1 = new Product("P1", "Laptop", 60000);

        /*
        ✔ Queue-based processing
        ✔ Payment transition
        ✔ Shipping transition
        ✔ End-to-end success


        Order order = new Order("O1", customer, List.of(p1));

        service.createOrder(order);

        service.processCurrentOrder();   // CREATED → PAID
        service.processShipping();    // PAID → SHIPPED

        // EXPECT: SHIPPED
        System.out.println(order.getOrderStatus());
        */


        /*
        ✔ No double shipping
        ✔ Safe retries
        ✔ Idempotency guarantee

        service.processShipping();    // Retry shipping
        service.processShipping();    // Retry again

        System.out.println(order.getOrderStatus()); // EXPECT: SHIPPED
        */


        /*
        ✔ CREATED → CANCELLED allowed
        ✔ Cancel logic correct

        Order order2 = new Order("O2", customer, List.of(p1));

        service.createOrder(order2);
        service.cancelOrder("O2");

        System.out.println(order2.getOrderStatus()); // EXPECT: CANCELLED

        */



        /*
        ✔ PAID → CANCELLED allowed
        ✔ State checks correct

        Order order3 = new Order("O3", customer, List.of(p1));

        service.createOrder(order3);
        service.processCurrentOrder();   // CREATED → PAID
        service.cancelOrder("O3");

        System.out.println(order3.getOrderStatus()); // EXPECT: CANCELLED
        */

        /*
        ✔ Invalid transition rejected
        ✔ Fail-fast behavior

        Order order = new Order("O_BAD", customer, List.of(p1));

        service.createOrder(order);
        service.processCurrentOrder();   // CREATED → PAID
        order.markCancelled();        // illegal mutation (simulating bug)

        service.processShipping();    // ❌ InvalidOrderStateException expected
        */

        /*
        ✔ SHIPPED → CANCELLED blocked
        ✔ State machine correctness

        Order order5 = new Order("O5", customer, List.of(p1));

        service.createOrder(order5);
        service.processCurrentOrder();   // PAID
        service.processShipping();    // SHIPPED

        service.cancelOrder("O5");    // ❌ exception expected
        */

        /*
        ✔ Missing order handling
        ✔ Clear domain error

        service.cancelOrder("UNKNOWN"); // ❌ OrderNotFoundException
        */

    }

}
