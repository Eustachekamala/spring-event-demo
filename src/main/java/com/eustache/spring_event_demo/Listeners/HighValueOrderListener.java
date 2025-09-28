package com.eustache.spring_event_demo.Listeners;

import com.eustache.spring_event_demo.Events.OrderCreattedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class HighValueOrderListener {
    // This listener would contain logic to handle high-value orders.
    @EventListener(condition = "#event.amount > 1000") // Trigger only for orders above 1000
    public void handleHighValueOrder(OrderCreattedEvent event) {
            System.out.println("High-value order detected! Order ID: " + event.getOrderId() + ", Amount: " + event.getAmount());

            throw new RuntimeException("High-value order detected!");
    }
}
