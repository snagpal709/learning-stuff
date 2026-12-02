package com.example.productservice.service;

import com.example.productservice.data.Product;
import com.example.productservice.data.repo.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductCrudService {

    private final ProductRepository productRepository;

    @Cacheable(cacheNames = "products", key = "#id", unless = "#result == null")
    public Optional<Product> getProductById(String id) {
        return productRepository.findById(id);
    }

}
