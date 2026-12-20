package com.glowvana.glowvana.controller;

import com.glowvana.glowvana.entity.Order;
import com.glowvana.glowvana.entity.OrderItem;
import com.glowvana.glowvana.entity.Product;
import com.glowvana.glowvana.entity.User;

import com.glowvana.glowvana.repository.ProductRepository;
import com.glowvana.glowvana.repository.UserRepository;

import com.glowvana.glowvana.service.OrderService;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderController(
            OrderService orderService,
            UserRepository userRepository,
            ProductRepository productRepository) {

        this.orderService = orderService;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    // Check whether logged-in user is ADMIN
    private void checkAdmin(HttpSession session) {

        Object role = session.getAttribute("loggedInUserRole");

        if (role == null || !"ADMIN".equalsIgnoreCase(role.toString())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only admin can perform this action");
        }
    }

    // CUSTOMER: Get only logged-in customer's orders
    @GetMapping
    public List<Order> getMyOrders(HttpSession session) {

        Long userId = (Long) session.getAttribute("loggedInUserId");

        if (userId == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Please login first");
        }

        return orderService.getOrdersByUserId(userId);
    }

    // ADMIN: Get all customers' orders
    @GetMapping("/admin")
    public List<Order> getAllOrders(HttpSession session) {

        checkAdmin(session);

        return orderService.getAllOrders();
    }

    // CUSTOMER: Place new order
    @PostMapping
    @Transactional
    public Order addOrder(
            @RequestBody Order order,
            HttpSession session) {

        Long userId = (Long) session.getAttribute("loggedInUserId");

        if (userId == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Please login first");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"));

        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No products in order");
        }

        order.setUser(user);

        // Set initial order status on the server
        order.setOrderStatus("Order Placed");

        List<OrderItem> savedItems = new ArrayList<>();

        for (OrderItem item : order.getItems()) {

            if (item.getProduct() == null
                    || item.getProduct().getProductId() == null
                    || item.getQuantity() == null
                    || item.getQuantity() <= 0) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid order item");
            }

            Product product = productRepository.findById(
                    item.getProduct().getProductId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Product not found"));

            item.setOrder(order);
            item.setProduct(product);
            item.setPrice(product.getPrice());

            savedItems.add(item);
        }

        order.setItems(savedItems);

        return orderService.saveOrder(order);
    }

    // ADMIN: Update order status
    @PatchMapping("/{id}/status")
    public Order updateOrderStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request,
            HttpSession session) {

        checkAdmin(session);

        String status = request.get("status");

        List<String> allowedStatuses = List.of(
                "Order Placed",
                "Ongoing Shipping",
                "Out for Delivery",
                "Delivered"
        );

        if (status == null || !allowedStatuses.contains(status)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid order status");
        }

        return orderService.updateOrderStatus(id, status);
    }
}