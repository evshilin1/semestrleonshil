package com.shilinleonov.shopservice.repository;

import com.shilinleonov.shopservice.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Long customerId);


    @Query("SELECT SUM(o.totalPrice) FROM Order o WHERE o.customer.id = :customerId AND o.status != 'CANCELLED'")
    Double getTotalSpentByCustomer(@Param("customerId") Long customerId);
}
