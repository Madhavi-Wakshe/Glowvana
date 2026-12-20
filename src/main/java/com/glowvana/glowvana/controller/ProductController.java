
package com.glowvana.glowvana.controller;

import com.glowvana.glowvana.entity.Category;
import com.glowvana.glowvana.entity.Product;
import com.glowvana.glowvana.repository.CategoryRepository;
import com.glowvana.glowvana.service.ProductService;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

    private final ProductService productService;
    private final CategoryRepository categoryRepository;

    public ProductController(
            ProductService productService,
            CategoryRepository categoryRepository) {

        this.productService = productService;
        this.categoryRepository = categoryRepository;
    }

    // ADMIN SECURITY CHECK
    private void checkAdmin(HttpSession session) {

        Object role = session.getAttribute("loggedInUserRole");

        if (role == null || !"ADMIN".equals(role.toString())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only admin can perform this action"
            );
        }
    }

    // GET ALL PRODUCTS - CUSTOMER AND ADMIN
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // ADD PRODUCT - ADMIN ONLY
    @PostMapping
    public Product addProduct(
            @RequestBody Product product,
            HttpSession session) {

        checkAdmin(session);

        if (product.getCategory() == null ||
                product.getCategory().getCategoryId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Category ID is required");
        }

        Long categoryId = product.getCategory().getCategoryId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));

        product.setCategory(category);

        return productService.saveProduct(product);
    }

    // EDIT PRODUCT - ADMIN ONLY
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product updatedProduct,
            HttpSession session) {

        checkAdmin(session);

        Product existingProduct = productService.getAllProducts()
                .stream()
                .filter(product -> product.getProductId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));

        if (updatedProduct.getCategory() == null ||
                updatedProduct.getCategory().getCategoryId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Category ID is required");
        }

        Long categoryId =
                updatedProduct.getCategory().getCategoryId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));

        existingProduct.setProductName(updatedProduct.getProductName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setStock(updatedProduct.getStock());
        existingProduct.setImageUrl(updatedProduct.getImageUrl());
        existingProduct.setCategory(category);

        return productService.saveProduct(existingProduct);
    }

    // DELETE PRODUCT - ADMIN ONLY
    @DeleteMapping("/{id}")
    public void deleteProduct(
            @PathVariable Long id,
            HttpSession session) {

        checkAdmin(session);

        productService.deleteProduct(id);
    }
}
