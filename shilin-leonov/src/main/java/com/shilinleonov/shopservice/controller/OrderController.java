package com.shilinleonov.shopservice.controller;

import com.shilinleonov.shopservice.model.Order;
import com.shilinleonov.shopservice.model.OrderStatus;
import com.shilinleonov.shopservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestParam Long customerId) {
        Order order = orderService.checkout(customerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PatchMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestParam String status) {
        return orderService.updateOrderStatus(id, status);
    }


    @GetMapping("/statistics")
    public ResponseEntity<Map<OrderStatus, List<Order>>> getStatistics() {
        return ResponseEntity.ok(orderService.getOrdersGroupedByStatus());
    }
}
