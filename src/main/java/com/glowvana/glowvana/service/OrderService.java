package com.glowvana.glowvana.service;

import com.glowvana.glowvana.entity.Order;
import com.glowvana.glowvana.repository.OrderRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Admin: All customers' orders
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc();
    }

    // Customer: Only logged-in user's orders
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUser_Id(userId);
    }

    // Save new order
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    // Update order status
    public Order updateOrderStatus(Long orderId, String status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setOrderStatus(status);

        return orderRepository.save(order);
    }
}