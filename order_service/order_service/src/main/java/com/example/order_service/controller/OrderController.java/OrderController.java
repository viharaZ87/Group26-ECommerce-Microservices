package com.example.order_service.controller.OrderController.java;

import com.example.order_service.entity.Order.java.Order;
import com.example.order_service.repository.OrderRepository.java.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {

        order.setStatus("PENDING");

        return repository.save(order);
    }

    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable Long id,
                             @RequestBody Order order) {

        Order existing =
                repository.findById(id).orElse(null);

        if(existing == null){
            return null;
        }

        existing.setStatus(order.getStatus());

        return repository.save(existing);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {

        repository.deleteById(id);

        return "Order deleted";
    }
}