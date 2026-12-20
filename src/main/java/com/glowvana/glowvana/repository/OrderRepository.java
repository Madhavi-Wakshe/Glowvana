package com.glowvana.glowvana.repository;

import com.glowvana.glowvana.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Customer ke apne orders
    List<Order> findByUser_Id(Long userId);

    // Admin ke liye sabhi customers ke orders
    List<Order> findAllByOrderByCreatedAtDesc();
}