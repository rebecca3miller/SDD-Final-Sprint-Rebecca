package com.example.finalsprint.services;

import com.example.finalsprint.entities.OrderItem;
import com.example.finalsprint.repositories.OrderItemRepository;
import com.example.finalsprint.entities.Product;
import com.example.finalsprint.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    public String saveOrderItem(OrderItem orderItem) {
        if (orderItem.getQuantity() < 1) {
            throw new IllegalArgumentException("Invalid quantity");
        }
        if (orderItem.getId() != null) {
            throw new IllegalArgumentException("New order item cannot have an ID");
        }
        if (orderItem.getProduct() == null || orderItem.getProduct().getId() == null) {
            throw new IllegalArgumentException("Product is required");
        }
        Product product = productRepository.findById(orderItem.getProduct().getId()).orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (orderItem.getQuantity() > product.getStock()) {
            throw new IllegalArgumentException("Out of stock");
        }
        product.setStock(product.getStock() - orderItem.getQuantity());

        productRepository.save(product);
        orderItem.setProduct(product);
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
