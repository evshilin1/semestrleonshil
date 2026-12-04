package com.shilinleonov.shopservice.model;

import jakarta.persistence.*;

@Entity
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;


    private String productName;
    private Double price;
    private Integer quantity;

    public OrderItem() {}
    public OrderItem(Order order, String productName, Double price, Integer quantity) {
        this.order = order;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public double getItemTotal() {
        return price * quantity;
    }

    public String getProductName() { return productName; }
    public Double getPrice() { return price; }
    public Integer getQuantity() { return quantity; }
}
