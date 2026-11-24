package org.example;

import java.time.*;
import java.time.zone.ZoneOffsetTransition;
import java.time.zone.ZoneRules;
import java.util.ArrayList;
import java.util.List;

public final class MaintenanceScheduler {

    private final Clock clock;

    public MaintenanceScheduler(Clock clock) {
        if (clock == null) {
            throw new IllegalArgumentException("clock mustn't be null");
        }
        this.clock = clock;
    }

    public MaintenanceWindow nextWindow(
            LocalDate date, LocalTime localStart, Duration duration,
            ZoneId zone, OverlapPolicy policy) {
        if (date == null) {
            throw new IllegalArgumentException("date mustn't be null");
        }
        if (localStart == null) {
            throw new IllegalArgumentException("localStart mustn't be null");
        }
        if (duration == null) {
            throw new IllegalArgumentException("duration mustn't be null");
        }
        if (zone == null) {
            throw new IllegalArgumentException("zone mustn't be null");
        }
        if (policy == null) {
            throw new IllegalArgumentException("policy mustn't be null");
        }
        if (duration.isZero() || duration.isNegative()) {
            throw new IllegalArgumentException("duration must be positive");
        }
        LocalDateTime localDateTime = LocalDateTime.of(date, localStart);
        ZoneRules rules = zone.getRules();
        ZoneOffsetTransition transition = rules.getTransition(localDateTime);

        if (transition != null && transition.isGap()) {
            throw new DateTimeException("Local time " + localDateTime + " does not exist in zone " + zone);
        }

        ZonedDateTime zoneDT = ZonedDateTime.ofLocal(localDateTime, zone, null);
        if (transition != null && transition.isOverlap()) {
            if (policy == OverlapPolicy.EARLIER) {
                zoneDT = zoneDT.withEarlierOffsetAtOverlap();
            } else {
                zoneDT = zoneDT.withLaterOffsetAtOverlap();
            }
        }

        Instant start = zoneDT.toInstant();
        return new MaintenanceWindow(start, start.plus(duration));
    }

    public List<MaintenanceWindow> upcomingWindows(
            int days, LocalTime localStart, Duration duration,
            ZoneId zone, OverlapPolicy policy) {
        if (days < 0) {
            throw new IllegalArgumentException("days must be positive) or 0");
        }
        if (days == 0) {
            return List.of();
        }
        LocalDate firstDate = LocalDate.now(clock.withZone(zone));
        List<MaintenanceWindow> result = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            result.add(nextWindow(firstDate.plusDays(i), localStart, duration, zone, policy));
        }
        return result;
    }
}