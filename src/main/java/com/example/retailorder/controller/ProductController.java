package com.example.retailorder.controller;

import com.example.retailorder.model.Product;
import com.example.retailorder.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // ✅ CREATE
    @PostMapping
    public Product createProduct(@RequestBody Product product,
                                 @RequestParam Long categoryId) {
        return productService.createProduct(product, categoryId);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product,
                                 @RequestParam Long categoryId) {
        return productService.updateProduct(id, product, categoryId);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}