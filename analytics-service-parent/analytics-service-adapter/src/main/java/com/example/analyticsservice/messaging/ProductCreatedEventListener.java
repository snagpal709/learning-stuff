package com.example.analyticsservice.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class ProductCreatedEventListener {

    private static final Logger log = LoggerFactory.getLogger(ProductCreatedEventListener.class);

    @KafkaListener(topics = "${analytics.events.product-created-topic}")
    public void onProductCreated(ProductCreatedEvent event) {
        log.info("Received ProductCreatedEvent: {}", event);
    }
}
