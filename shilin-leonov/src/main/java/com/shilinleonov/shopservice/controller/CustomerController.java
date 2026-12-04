package com.shilinleonov.shopservice.controller;

import com.shilinleonov.shopservice.model.Customer;
import com.shilinleonov.shopservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final OrderService orderService;

    public CustomerController(OrderService orderService) {
        this.orderService = orderService;
    }

    public static class CustomerRequest {
        public String name;
        public String email;
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody CustomerRequest request) {
        Customer customer = orderService.createCustomer(request.name, request.email);
        return ResponseEntity.status(HttpStatus.CREATED).body(customer);
    }
}
