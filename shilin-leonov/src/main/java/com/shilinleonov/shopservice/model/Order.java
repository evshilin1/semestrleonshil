package com.shilinleonov.shopservice.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private LocalDateTime orderDate;
    private double totalPrice;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    public Order() {}

    public Order(Customer customer) {
        this.customer = customer;
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.NEW;
    }

    public void addItem(Product product, int quantity) {
        OrderItem item = new OrderItem(this, product.getName(), product.getPrice(), quantity);
        items.add(item);
        recalculateTotal();
    }

    private void recalculateTotal() {
        this.totalPrice = items.stream().mapToDouble(OrderItem::getItemTotal).sum();
    }

    public void confirm() {
        if (this.status != OrderStatus.NEW) throw new IllegalStateException("Можно подтвердить только новый заказ");
        this.status = OrderStatus.CONFIRMED;
    }

    public void complete() {
        if (this.status != OrderStatus.CONFIRMED) throw new IllegalStateException("Можно завершить только подтвержденный заказ");
        this.status = OrderStatus.COMPLETED;
    }

    public void cancel() {
        if (this.status == OrderStatus.COMPLETED || this.status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Нельзя отменить завершенный или уже отмененный заказ");
        }
        this.status = OrderStatus.CANCELLED;
    }


    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public double getTotalPrice() { return totalPrice; }
    public OrderStatus getStatus() { return status; }
    public List<OrderItem> getItems() { return items; }
}
