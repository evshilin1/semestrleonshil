package com.shilinleonov.shopservice.model;

import jakarta.persistence.*;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cart_id")
    private Cart cart;

    public Customer() {}
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.cart = new Cart();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Cart getCart() { return cart; }
}
