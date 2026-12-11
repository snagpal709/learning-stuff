package com.example.productservice.messaging;

import com.example.productservice.data.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProductEventPublisher {

    private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;

    @Value("${product.events.topic}")
    private String productEventsTopic;

    public void publishProductCreated(Product product) {
        ProductCreatedEvent event = new ProductCreatedEvent(
                product.getId(),
                product.getName(),
                product.getDescription(),
                Instant.now()
        );

        kafkaTemplate.send(productEventsTopic, product.getId(), event)
                .whenComplete((result, exception) -> {
                    if (exception != null) {
                        log.error("Failed to publish ProductCreatedEvent for product {}", product.getId(), exception);
                        return;
                    }
                    log.info("Published ProductCreatedEvent for product {} to topic {} at partition {}, offset {}",
                            product.getId(), productEventsTopic,
                            result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
                });
    }
}
