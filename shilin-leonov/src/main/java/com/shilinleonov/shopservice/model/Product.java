package com.shilinleonov.shopservice.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;
    private Integer stock;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Product() {}
    public Product(String name, String description, Double price, Integer stock, Category category) {
        validatePrice(price);
        validateStock(stock);
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }


    public void decreaseStock(int quantity) {
        if (this.stock < quantity) {
            throw new RuntimeException("Недостаточно товара на складе");
        }
        this.stock -= quantity;
    }

    public void updateDetails(String name, String description, Double price, Integer stock) {
        validatePrice(price);
        validateStock(stock);
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    private void validatePrice(Double price) {
        if (price == null || price <= 0) throw new IllegalArgumentException("Цена должна быть больше нуля");
    }

    private void validateStock(Integer stock) {
        if (stock == null || stock < 0) throw new IllegalArgumentException("Остаток не может быть отрицательным");
    }


    public Long getId() { return id; }
    public String getName() { return name; }
    public Double getPrice() { return price; }
    public Integer getStock() { return stock; }
    public Category getCategory() { return category; }
}
