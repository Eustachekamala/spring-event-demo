package com.eustache.spring_event_demo.Listeners;

import com.eustache.spring_event_demo.Events.OrderCreattedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class LogOrderDetailsListener {
    // This listener would contain logic to log order details when an order is created.
    @EventListener
    @Async // Run this listener asynchronously
    public void logOrderDetails(OrderCreattedEvent event) throws InterruptedException {
        System.out.println("Order Placed For Order ID: " + event.getOrderId());
        Thread.sleep(1000); // Simulate delay
        System.out.println("Order Details Logged For Order ID: " + event.getOrderId());
    }
}
