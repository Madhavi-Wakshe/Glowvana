
package com.glowvana.glowvana.controller;

import com.glowvana.glowvana.entity.OrderItem;
import com.glowvana.glowvana.service.OrderItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
@CrossOrigin
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping
    public List<OrderItem> getAllOrderItems() {
        return orderItemService.getAllOrderItems();
    }

    @PostMapping
    public OrderItem addOrderItem(@RequestBody OrderItem item) {
        return orderItemService.saveOrderItem(item);
    }
}
