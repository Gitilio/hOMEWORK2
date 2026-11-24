package org.example;

import java.time.Duration;
import java.time.Instant;

public record MaintenanceWindow (Instant start, Instant end) {
    public MaintenanceWindow {
        if (start == null) {
            throw new IllegalArgumentException("start mustn't be null or empty");
        }
        if (end == null) {
            throw new IllegalArgumentException("end mustn't be null or empty");
        }
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("process can't finish before it started");
        }

    }

    public Duration duration() {
        return Duration.between(start, end);

    }
}
