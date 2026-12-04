package com.shilinleonov.shopservice.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    public Cart() {}

    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Количество должно быть больше нуля");
        if (product.getStock() < quantity) throw new IllegalArgumentException("Недостаточно товара на складе");


        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                int newQuantity = item.getQuantity() + quantity;
                if (product.getStock() < newQuantity) {
                    throw new IllegalArgumentException("Недостаточно товара на складе для добавления");
                }
                item.setQuantity(newQuantity);
                return;
            }
        }

        CartItem newItem = new CartItem(this, product, quantity);
        items.add(newItem);
    }

    public void changeQuantity(Long productId, int newQuantity) {
        if (newQuantity <= 0) throw new IllegalArgumentException("Количество должно быть больше нуля");
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(productId)) {
                if (item.getProduct().getStock() < newQuantity) {
                    throw new IllegalArgumentException("Недостаточно товара на складе");
                }
                item.setQuantity(newQuantity);
                return;
            }
        }
        throw new RuntimeException("Товар не найден в корзине");
    }

    public void removeProduct(Long productId) {
        items.removeIf(item -> item.getProduct().getId().equals(productId));
    }

    public void clear() {
        items.clear();
    }

    public double calculateTotal() {
        return items.stream().mapToDouble(CartItem::getItemTotal).sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> getItems() { return items; }

    public double getTotalPrice() {
        return calculateTotal();
    }
}
