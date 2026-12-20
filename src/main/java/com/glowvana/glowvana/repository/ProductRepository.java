package com.glowvana.glowvana.repository;

import com.glowvana.glowvana.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByCategory_CategoryId(Long categoryId);

}