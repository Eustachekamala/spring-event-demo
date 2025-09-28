package com.eustache.spring_event_demo.Events;

public class OrderCreattedEvent {
    private final String orderId;
    private final double amount;

    public OrderCreattedEvent(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }
    public String getOrderId() {
        return orderId;
    }
    public double getAmount() {
        return amount;
    }
}
