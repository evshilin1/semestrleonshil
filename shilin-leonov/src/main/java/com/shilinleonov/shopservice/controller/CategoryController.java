package com.shilinleonov.shopservice.controller;

import com.shilinleonov.shopservice.model.Category;
import com.shilinleonov.shopservice.service.CatalogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CatalogService catalogService;

    public CategoryController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return catalogService.getAllCategories();
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        Category created = catalogService.createCategory(category.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
