package com.example.analyticsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AnalyticsServiceApplication {

    static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(AnalyticsServiceApplication.class, args);
    }

}