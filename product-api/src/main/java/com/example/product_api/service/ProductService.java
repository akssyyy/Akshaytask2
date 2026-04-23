package com.example.product_api.service;

import com.example.product_api.domain.Product;
import com.example.product_api.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.example.product_api.exception.ProductNotFoundException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public Product create(String name) {
        Product product = new Product(name);
        return productRepository.save(product);
    }



    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }



    public List<Product> findAll() {
        return productRepository.findAll();
    }


    public Product update(Long id, String name) {
        Product product = findById(id);
        product.setName(name);
        return productRepository.save(product);
    }


    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}
