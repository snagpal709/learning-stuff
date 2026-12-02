package com.example.productservice.api;

import com.example.productservice.api.dto.CreateProductRequest;
import com.example.productservice.data.Product;
import com.example.productservice.data.repo.ProductRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
@Slf4j
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@Valid @RequestBody CreateProductRequest request) {
        log.info("Product create request for {}", request.name());
        Product newProduct = productRepository.save(Product.builder().name(request.name()).
                description(request.description()).build());
        log.info("Product ID: {}", newProduct.getId());
        return newProduct;
    }

}
