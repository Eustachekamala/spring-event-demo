package com.eustache.spring_event_demo.Listeners;

import com.eustache.spring_event_demo.Events.OrderCreattedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {
    @EventListener
    @Async // Run this listener asynchronously
    public void handleOrderCreatedAndSendEmail(OrderCreattedEvent event) throws InterruptedException {
        // Simulate sending an email notification
        System.out.println("EmailNotificationListener: Sending email for order: " + event.getOrderId());
        Thread.sleep(3000); // Simulate delay
        System.out.println("EmailNotificationListener: Email sent for order: " + event.getOrderId());
    }
}
