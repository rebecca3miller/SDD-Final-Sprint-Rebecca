package com.example.finalsprint.services;

import com.example.finalsprint.entities.OrderItem;
import com.example.finalsprint.repositories.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    public String saveOrderItem(OrderItem orderItem) {
        if (orderItem.getQuantity() < 1) {
            throw new IllegalArgumentException("Invalid quantity");
        }
        orderItemRepository.save(orderItem);
        return "OrderItem saved successfully";
    }

    public Optional<OrderItem> getOrderItemById(Long orderItemId) {
        return orderItemRepository.findById(orderItemId);
    }

    public Iterable<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    public void deleteAllOrderItems(Long id) {
        orderItemRepository.deleteById(id);
    }
}
