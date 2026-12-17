package com.example.finalsprint.bst;

import com.example.finalsprint.entities.Order;

public class OrderNode {

    private Order order;
    private OrderNode left;
    private OrderNode right;

    public OrderNode(Order order) {
        this.order = order;
        this.left = null;
        this.right = null;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public OrderNode getLeft() {
        return left;
    }

    public void setLeft(OrderNode left) {
        this.left = left;
    }

    public OrderNode getRight() {
        return right;
    }

    public void setRight(OrderNode right) {
        this.right = right;
    }
}
