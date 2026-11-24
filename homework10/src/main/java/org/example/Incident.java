package org.example;

import java.time.Duration;
import java.time.Instant;

public record Incident (
    String id,
    String service,
    Instant startedAt,
    Instant resolvedAt) {

    public Incident{
        if( id == null || id.isBlank() ){
            throw new IllegalArgumentException("id mustn't be null or empty");
        }
        if( service == null || service.isBlank() ){
            throw new IllegalArgumentException("service mustn't be null or empty");
        }
        if( startedAt == null){
            throw new IllegalArgumentException("startedAt mustn't be null");
        }
        if( resolvedAt == null ){
            throw new IllegalArgumentException("resolvedAt mustn't be null");
        }
        if( resolvedAt.isBefore(startedAt)){
            throw new IllegalArgumentException("process can't finish before it started");
        }
    }
    public Duration duration() {
        return Duration.between(startedAt, resolvedAt);

    }
}
