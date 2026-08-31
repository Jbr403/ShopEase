package com.ecommerce.controller;

import com.ecommerce.model.Product;
import com.ecommerce.model.Category;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.CategoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

    private final ProductRepository products;
    private final CategoryRepository categories;

    public ProductController(ProductRepository products,
                             CategoryRepository categories) {
        this.products = products;
        this.categories = categories;
    }

    @GetMapping
    public List<Product> all() {
        return products.findAll();
    }

    @GetMapping("/{id}")
    public Product one(@PathVariable Long id) {
        return products.findById(id).orElseThrow();
    }

    @GetMapping("/category/{id}")
    public List<Product> byCategory(@PathVariable Long id) {
        return products.findByCategory_Id(id);
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String q) {
        return products.findByNameContainingIgnoreCase(q);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Product p) {

        // Make sure the category exists in MySQL
        if (p.getCategory() == null || p.getCategory().getId() == null) {
            return ResponseEntity.badRequest()
                    .body("Please select a valid category.");
        }

        Category category = categories.findById(p.getCategory().getId())
                .orElse(null);

        if (category == null) {
            return ResponseEntity.badRequest()
                    .body("Category does not exist.");
        }

        // Use the managed Category entity
        p.setCategory(category);

        // Basic validation
        if (p.getName() == null || p.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Product name is required.");
        }

        if (p.getPrice() < 0) {
            return ResponseEntity.badRequest()
                    .body("Price cannot be negative.");
        }

        if (p.getStock() < 0) {
            return ResponseEntity.badRequest()
                    .body("Stock cannot be negative.");
        }

        return ResponseEntity.ok(products.save(p));
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody Product p) {

        p.setId(id);

        if (p.getCategory() != null &&
            p.getCategory().getId() != null) {

            Category category =
                    categories.findById(p.getCategory().getId())
                            .orElseThrow();

            p.setCategory(category);
        }

        return products.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        products.deleteById(id);
    }
}