
package com.example.product_api.controller;

import com.example.product_api.domain.Product;
import com.example.product_api.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.create(product.getName());
    }

    // READ ONE (GET)
    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id) {
        return productService.findById(id);
    }

    // READ ALL (GET)
    @GetMapping
    public List<Product> findAll() {
        return productService.findAll();
    }

    // UPDATE (PUT)
    @PutMapping("/{id}")
    public Product update(
            @PathVariable Long id,
            @RequestBody Product product) {
        return productService.update(id, product.getName());
    }

    // DELETE (DELETE)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}

