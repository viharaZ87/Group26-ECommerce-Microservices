package com.example.order_service.repository.OrderRepository.java;

import com.example.order_service.entity.Order.java.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}