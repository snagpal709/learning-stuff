package com.example.productservice.messaging;

import java.time.Instant;

public record ProductCreatedEvent(
        String productId,
        String name,
        String description,
        Instant occurredAt
) {
}
