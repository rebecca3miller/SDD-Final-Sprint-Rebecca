package com.example.finalsprint.bst;

import com.example.finalsprint.entities.Order;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrderBSTTest {
    
    private Order createOrder(int priorityLevel) {
        Order order = new Order();
        order.setPriorityLevel(priorityLevel);
        return order;
    }
    
    @Test
    public void testInsertOrder() {
        OrderBST tree = new OrderBST();
        
        tree.insert(createOrder(3));
        
        assertEquals(1, tree.inorder().size());
        assertEquals(3, tree.inorder().get(0).getPriorityLevel());
    }
    
    @Test
    public void testInsertMultipleOrders() {
        OrderBST tree = new OrderBST();

        tree.insert(createOrder(3));
        tree.insert(createOrder(1));
        tree.insert(createOrder(5));
        
        assertEquals(3, tree.inorder().size());
    }
    
    @Test
    public void testInorderTraveral() {
        OrderBST tree = new OrderBST();

        tree.insert(createOrder(3));
        tree.insert(createOrder(1));
        tree.insert(createOrder(5));
        tree.insert(createOrder(2));
        tree.insert(createOrder(4));
        
        List<Order> orders = tree.inorder();

        assertEquals(1, orders.get(0).getPriorityLevel());
        assertEquals(2, orders.get(1).getPriorityLevel());
        assertEquals(3, orders.get(2).getPriorityLevel());
        assertEquals(4, orders.get(3).getPriorityLevel());
        assertEquals(5, orders.get(4).getPriorityLevel());
    }

    @Test
    public void testFindHighest() {
        OrderBST tree = new OrderBST();

        tree.insert(createOrder(3));
        tree.insert(createOrder(1));
        tree.insert(createOrder(5));

        assertEquals(5, tree.findHighest().getPriorityLevel());
    }

    @Test
    public void testFindLowest() {
        OrderBST tree = new OrderBST();

        tree.insert(createOrder(3));
        tree.insert(createOrder(1));
        tree.insert(createOrder(5));

        assertEquals(1, tree.findLowest().getPriorityLevel());
    }

    @Test
    public void testEmptyTree() {
        OrderBST tree = new OrderBST();

        assertTrue(tree.inorder().isEmpty());
        assertNull(tree.findHighest());
        assertNull(tree.findLowest());
    }

    @Test
    public void testDuplicatePriorities() {
        OrderBST tree = new OrderBST();
        
        Order firstOrder = createOrder(3);
        Order secondOrder = createOrder(3);

        tree.insert(firstOrder);
        tree.insert(secondOrder);
        
        List<Order> orders = tree.inorder();
        
        assertEquals(2, orders.size());
        assertSame(firstOrder, orders.get(0));
        assertSame(secondOrder, orders.get(1));
    }
}
