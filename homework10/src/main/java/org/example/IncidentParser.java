package org.example;

import java.time.Instant;
import java.time.format.DateTimeParseException;

public class IncidentParser {

    private IncidentParser() {
    }

    public static Incident parse(String line) {
        if (line == null) {
            throw new IllegalArgumentException("line mustn't be null");
        }
        String[] args = line.split(";", -1);
        if (args.length != 4) {
            throw new IllegalArgumentException("parser accept lines only with 4 arguments");
        }
        String id = args[0].trim();
        String service = args[1].trim();
        Instant startedAt;
        try {
            startedAt = Instant.parse(args[2].trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid startedAt", e);
        }
        Instant resolvedAt;
        try {
            resolvedAt = Instant.parse(args[3].trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid resolvedAt", e);
        }

        return new Incident(id, service, startedAt, resolvedAt);
    }
}
