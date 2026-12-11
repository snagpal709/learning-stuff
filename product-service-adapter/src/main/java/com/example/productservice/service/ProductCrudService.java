package com.example.productservice.service;

import com.example.productservice.api.dto.CreateProductRequest;
import com.example.productservice.data.Product;
import com.example.productservice.data.repo.ProductRepository;
import com.example.productservice.messaging.ProductEventPublisher;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductCrudService {

    private final ProductRepository productRepository;
    private final ProductEventPublisher productEventPublisher;

    public Product createProduct(CreateProductRequest request) {
        Product product = productRepository.save(Product.builder()
                .name(request.name())
                .description(request.description())
                .build());
        productEventPublisher.publishProductCreated(product);
        return product;
    }

    @Cacheable(cacheNames = "products", key = "#id", unless = "#result == null")
    public Optional<Product> getProductById(String id) {
        return productRepository.findById(id);
    }

}
