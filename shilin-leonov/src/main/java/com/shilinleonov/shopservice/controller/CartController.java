package com.shilinleonov.shopservice.controller;

import com.shilinleonov.shopservice.model.dto.CartRequest;
import com.shilinleonov.shopservice.model.Cart;
import com.shilinleonov.shopservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers/{customerId}/cart")
public class CartController {
    private final OrderService orderService;

    public CartController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<Cart> getCart(@PathVariable Long customerId) {
        Cart cart = orderService.getCartByCustomerId(customerId);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/items")
    public ResponseEntity<Cart> addToCart(@PathVariable Long customerId, @RequestBody CartRequest request) {
        Cart cart = orderService.addToCart(customerId, request.productId, request.quantity);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Cart> removeItemFromCart(
            @PathVariable Long customerId,
            @PathVariable Long productId) {

        Cart updatedCart = orderService.removeProductFromCart(customerId, productId);
        return ResponseEntity.ok(updatedCart);
    }
}
