package com.eustache.spring_event_demo.Services;

import com.eustache.spring_event_demo.Events.OrderCreattedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderService(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public  void createOrder(String orderId, double orderAmount) {
        // Order creation logic
        System.out.println("Order created with ID: " + orderId);
        // Publish event
        applicationEventPublisher.publishEvent(new OrderCreattedEvent(orderId, orderAmount));
    }
}
