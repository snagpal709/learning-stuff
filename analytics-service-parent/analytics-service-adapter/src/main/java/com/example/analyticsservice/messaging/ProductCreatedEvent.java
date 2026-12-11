package com.example.analyticsservice.messaging;

import java.time.Instant;

public record ProductCreatedEvent(
        String productId,
        String name,
        String description,
        Instant occurredAt
) {
}
