package com.example.productservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ProductServiceApplication {

    static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(ProductServiceApplication.class, args);

        ProductServiceProperties properties = context.getBean(ProductServiceProperties.class);
        System.out.println("Dummy property value from config" + properties.getDummyProperty());
    }

}