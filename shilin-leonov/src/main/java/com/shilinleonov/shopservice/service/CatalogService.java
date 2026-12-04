package com.shilinleonov.shopservice.service;

import com.shilinleonov.shopservice.exception.ProductNotFoundException;
import com.shilinleonov.shopservice.model.Category;
import com.shilinleonov.shopservice.model.Product;
import com.shilinleonov.shopservice.repository.CategoryRepository;
import com.shilinleonov.shopservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatalogService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public CatalogService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(String name) {
        return categoryRepository.save(new Category(name));
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Объект с идентификатором " + id + " не найден"));
    }

    public List<Product> getFilteredProducts(String name, Long categoryId, Double minPrice, Double maxPrice, String sortBy) {
        List<Product> products = productRepository.findByNameContainingIgnoreCase(name == null ? "" : name);


        return products.stream()
                .filter(p -> categoryId == null || p.getCategory().getId().equals(categoryId))
                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)

                .sorted(getComparator(sortBy))
                .collect(Collectors.toList());
    }

    private Comparator<Product> getComparator(String sortBy) {
        if ("price_asc".equals(sortBy)) return Comparator.comparing(Product::getPrice);
        if ("price_desc".equals(sortBy)) return Comparator.comparing(Product::getPrice).reversed();
        if ("name".equals(sortBy)) return Comparator.comparing(Product::getName);
        return Comparator.comparing(Product::getId);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Товар не найден");
        }
        productRepository.deleteById(id);
    }
}
