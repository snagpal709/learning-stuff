package com.example.productservice;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "product.service")
@Data
public class ProductServiceProperties {

    private String dummyProperty;

}
