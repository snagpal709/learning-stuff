package com.example.productservice.api;

import com.example.productservice.api.dto.CreateProductRequest;
import com.example.productservice.data.Product;
import com.example.productservice.data.repo.ProductRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@Valid @RequestBody CreateProductRequest request) {
        return productRepository.save(Product.builder().name(request.name()).
                description(request.description()).build());
    }
}
