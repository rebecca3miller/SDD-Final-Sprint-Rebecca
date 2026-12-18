package com.example.finalsprint.services;

import com.example.finalsprint.entities.OrderItem;
import com.example.finalsprint.entities.Product;
import com.example.finalsprint.repositories.OrderItemRepository;
import com.example.finalsprint.repositories.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderItemServiceTest {

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderItemService orderItemService;

    // Create a sample product
    private Product createProduct(int stock) {
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setStock(stock);
        return product;
    }

    // Create a sample order item
    private OrderItem createOrderItem(Product product, int quantity) {
        OrderItem orderItem = new OrderItem();
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        return orderItem;
    }

    @Test
    public void testSaveOrderItem() {
        Product product = createProduct(5);
        OrderItem orderItem = createOrderItem(product, 2);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        String result = orderItemService.saveOrderItem(orderItem);

        assertEquals("OrderItem saved successfully", result);

        verify(orderItemRepository).save(orderItem);
    }

    @Test
    public void testStockReduction() {
        Product product = createProduct(5);
        OrderItem orderItem = createOrderItem(product, 2);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        orderItemService.saveOrderItem(orderItem);

        assertEquals(3, product.getStock());

        verify(productRepository).save(product);
    }

    @Test
    public void testOutOfStock() {
        Product product = createProduct(3);
        OrderItem orderItem = createOrderItem(product, 5);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderItemService.saveOrderItem(orderItem)
        );

        assertEquals("Out of stock", exception.getMessage());
        assertEquals(3, product.getStock());

        verify(orderItemRepository, never()).save(orderItem);
    }

    @Test
    public void testZeroQuantity() {
        Product product = createProduct(5);
        OrderItem orderItem = createOrderItem(product, 0);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderItemService.saveOrderItem(orderItem)
        );

        assertEquals("Invalid quantity", exception.getMessage());
    }

    @Test
    public void testNegativeQuantity() {
        Product product = createProduct(5);
        OrderItem orderItem = createOrderItem(product, -2);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderItemService.saveOrderItem(orderItem)
        );

        assertEquals("Invalid quantity", exception.getMessage());
    }
}
