package com.eustache.spring_event_demo.Controller;

import com.eustache.spring_event_demo.Services.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create/{orderId}")
    public String createOrder(
          @PathVariable String orderId,
          @RequestParam double amount
    ) {
        orderService.createOrder(orderId, amount);
        return "Order creation initiated for ID: " + orderId + " with amount: " + amount;
    }
}
