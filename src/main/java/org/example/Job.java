package org.example;

import java.time.Instant;

public record Job(
        String uid,
        String name,
        Instant createdAt,
        String url
) {}