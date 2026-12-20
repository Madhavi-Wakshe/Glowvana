
package com.glowvana.glowvana.repository;

import com.glowvana.glowvana.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
