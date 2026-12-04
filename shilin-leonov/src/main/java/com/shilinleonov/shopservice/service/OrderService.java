package com.shilinleonov.shopservice.service;

import com.shilinleonov.shopservice.exception.*;
import com.shilinleonov.shopservice.model.*;
import com.shilinleonov.shopservice.repository.CustomerRepository;
import com.shilinleonov.shopservice.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final CatalogService catalogService;

    public OrderService(CustomerRepository customerRepository, OrderRepository orderRepository, CatalogService catalogService) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
        this.catalogService = catalogService;
    }

    public Customer createCustomer(String name, String email) {
        return customerRepository.save(new Customer(name, email));
    }

    @Transactional
    public Cart addToCart(Long customerId, Long productId, int quantity) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ProductNotFoundException("Покупатель не найден"));
        Product product = catalogService.getProductById(productId);

        try {
            customer.getCart().addProduct(product, quantity);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("Недостаточно")) throw new InsufficientStockException(e.getMessage());
            throw new InvalidQuantityException(e.getMessage());
        }

        return customerRepository.save(customer).getCart();
    }

    @Transactional
    public Order checkout(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ProductNotFoundException("Покупатель не найден"));
        Cart cart = customer.getCart();

        if (cart.isEmpty()) {
            throw new EmptyCartException("Нельзя оформить пустую корзину");
        }

        Order order = new Order(customer);


        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            try {
                product.decreaseStock(cartItem.getQuantity());
            } catch (RuntimeException e) {
                throw new InsufficientStockException("Недостаточно товара " + product.getName());
            }
            order.addItem(product, cartItem.getQuantity());
        }

        cart.clear();
        customerRepository.save(customer);
        return orderRepository.save(order);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Заказ не найден"));
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, String newStatus) {
        Order order = getOrderById(orderId);
        try {
            switch (newStatus.toUpperCase()) {
                case "CONFIRMED": order.confirm(); break;
                case "COMPLETED": order.complete(); break;
                case "CANCELLED": order.cancel(); break;
                default: throw new IllegalArgumentException("Неизвестный статус");
            }
        } catch (IllegalStateException | IllegalArgumentException e) {
            throw new InvalidOrderStateException(e.getMessage());
        }
        return orderRepository.save(order);
    }




    public Map<OrderStatus, List<Order>> getOrdersGroupedByStatus() {
        return orderRepository.findAll().stream()
                .collect(Collectors.groupingBy(Order::getStatus));
    }


    public Double getCustomerTotalSpent(Long customerId) {
        return orderRepository.findByCustomerId(customerId).stream()
                .filter(o -> o.getStatus() != OrderStatus.CANCELLED)
                .mapToDouble(Order::getTotalPrice)
                .sum();
    }

    public Cart getCartByCustomerId(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ProductNotFoundException("Покупатель с ID " + customerId + " не найден"));
        return customer.getCart();
    }

    @Transactional
    public Cart removeProductFromCart(Long customerId, Long productId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ProductNotFoundException("Покупатель не найден"));


        customer.getCart().removeProduct(productId);


        return customerRepository.save(customer).getCart();
    }
}
