package com.example.finalsprint.bst;

import com.example.finalsprint.entities.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderBST {

    private OrderNode root;

    public OrderBST() {
        root = null;
    }

    public void insert(Order order) {
        root = insertNode(root, order);
    }

    private OrderNode insertNode(OrderNode node, Order order) {
        if (node == null) {
            return new OrderNode(order);
        }
        if (order.getPriorityLevel() < node.getOrder().getPriorityLevel()) {
            node.setLeft(insertNode(node.getLeft(), order));
        } else {
            node.setRight(insertNode(node.getRight(), order));
        }
        return node;
    }

    public List<Order> inorder() {
        List<Order> orders = new ArrayList<>();
        inorderTraversal(root, orders);
        return orders;
    }

    private void inorderTraversal(OrderNode node, List<Order> orders) {
        if (node == null) {
            return;
        }

        inorderTraversal(node.getLeft(), orders);
        orders.add(node.getOrder());
        inorderTraversal(node.getRight(), orders);
    }

    public Order findHighest() {
        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current.getOrder();
    }

    public Order findLowest() {
        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current.getOrder();
    }
}
