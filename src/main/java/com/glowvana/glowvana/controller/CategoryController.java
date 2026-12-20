
package com.glowvana.glowvana.controller;

import com.glowvana.glowvana.entity.Category;
import com.glowvana.glowvana.service.CategoryService;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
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

    // GET ALL CATEGORIES
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    // ADD CATEGORY - ADMIN ONLY
    @PostMapping
    public Category addCategory(
            @RequestBody Category category,
            HttpSession session) {

        checkAdmin(session);

        return categoryService.saveCategory(category);
    }

    // DELETE CATEGORY - ADMIN ONLY
    @DeleteMapping("/{id}")
    public void deleteCategory(
            @PathVariable Long id,
            HttpSession session) {

        checkAdmin(session);

        categoryService.deleteCategory(id);
    }
}
