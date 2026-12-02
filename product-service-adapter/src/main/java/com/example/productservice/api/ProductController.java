package com.example.productservice.api;

import com.example.productservice.api.dto.CreateProductRequest;
import com.example.productservice.data.Product;
import com.example.productservice.data.repo.ProductRepository;
import com.example.productservice.service.ProductCrudService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
@Slf4j
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductCrudService productCrudService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@Valid @RequestBody CreateProductRequest request) {
        log.info("Product create request for {}", request.name());
        Product newProduct = productRepository.save(Product.builder().name(request.name()).
                description(request.description()).build());
        log.info("Product ID: {}", newProduct.getId());
        return newProduct;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return productCrudService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
