package com.example.finalsprint.controllers;

import com.example.finalsprint.entities.OrderItem;
import com.example.finalsprint.services.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/orderItems")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @PostMapping()
    public ResponseEntity<String> saveNewOrderItem(@RequestBody OrderItem orderItem) {
        try{
            return ResponseEntity.ok(orderItemService.saveOrderItem(orderItem));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/getAllOrderItems")
    public ResponseEntity<Iterable<OrderItem>> getAllOrderItems() {
        return ResponseEntity.ok(orderItemService.getAllOrderItems());
    }

    @GetMapping("/{orderItemId}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable Long orderItemId) {
        return ResponseEntity.ok(orderItemService.getOrderItemById(orderItemId).orElseThrow(() -> new RuntimeException("Order item not found")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrderItemById(@PathVariable Long id) {
        orderItemService.deleteAllOrderItems(id);
        return ResponseEntity.ok("Order item deleted successfully");
    }
}
