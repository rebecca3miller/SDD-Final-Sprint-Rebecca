package com.example.finalsprint.services;

import com.example.finalsprint.entities.Order;
import com.example.finalsprint.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public String saveOrder(Order order) {
        if (order.getPriorityLevel() < 1) {
            throw new IllegalArgumentException("Invalid order priority level");
        }
        orderRepository.save(order);
        return "Order saved";
    }

    public Optional<Order> getOrderById(Long orderId) {
        return orderRepository.findById(orderId);
    }

    public Iterable<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void deleteOrderById(Long orderId) {
        orderRepository.deleteById(orderId);
    }
}
