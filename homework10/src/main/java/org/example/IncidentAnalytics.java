package org.example;


import java.math.BigInteger;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class IncidentAnalytics {

    private IncidentAnalytics() {
    }

    public static Duration totalDowntime(List<Incident> incidents){
        if (incidents == null) {
            throw new IllegalArgumentException("incidents mustn't be null");
        }
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("incidents mustn't contain null args");
            }
        }

        Duration total = Duration.ZERO;

        for (Incident i : incidents) {
            total = total.plus(i.duration());
        }
        return total;
    }
    public static Duration averageDowntime(List<Incident> incidents){
        if (incidents == null) {
            throw new IllegalArgumentException("incidents mustn't be null");
        }
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("incidents mustn't contain null args");
            }
        }

        if (incidents.isEmpty()) {
            return Duration.ZERO;
        }

        BigInteger nanosecs = BigInteger.ZERO;
        for (Incident incident : incidents) {
            nanosecs = nanosecs.add(toNanosecs(incident.duration()));
        }

        BigInteger averageNanosecs = nanosecs.divide(BigInteger.valueOf(incidents.size()));
        BigInteger[] secondsAndNanosecs = averageNanosecs.divideAndRemainder(BigInteger.valueOf(1000000000));

        return Duration.ofSeconds(
                secondsAndNanosecs[0].longValueExact(),
                secondsAndNanosecs[1].longValueExact()
        );
    }
    public static Optional<Incident> longestIncident(List<Incident> incidents){
        if (incidents == null) {
            throw new IllegalArgumentException("incidents mustn't be null");
        }
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("incidents mustn't contain null args");
            }
        }

        Incident longest = null;
        for (Incident candidate : incidents) {
            if (longest == null || longer(candidate, longest)) {
                longest = candidate;
            }
        }
        return Optional.ofNullable(longest);
    }
    public static Map<LocalDate, List<Incident>> groupByStartDate(
            List<Incident> incidents, ZoneId zone){
        if (incidents == null) {
            throw new IllegalArgumentException("incidents mustn't be null");
        }
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("incidents mustn't contain null args");
            }
        }
        if (zone == null) {
            throw new IllegalArgumentException("zone must not be null");
        }

        Map<LocalDate, List<Incident>> result = new TreeMap<>();

        for (Incident incident : incidents) {
            LocalDate localDate = incident.startedAt().atZone(zone).toLocalDate();
            result.computeIfAbsent(localDate, ignored -> new ArrayList<>()).add(incident);
        }

        Comparator<Incident> byStartThenId =
                Comparator.comparing(Incident::startedAt)
                        .thenComparing(Incident::id);

        for (List<Incident> group : result.values()) {
            group.sort(byStartThenId);
        }

        return result;
    }

    private static BigInteger toNanosecs(Duration duration) {
        return BigInteger.valueOf(duration.getSeconds()).multiply(BigInteger.valueOf(1000000000)).add(BigInteger.valueOf(duration.getNano()));
    }
    private static boolean longer(Incident duration, Incident longest) {
        int byDuration = duration.duration().compareTo(longest.duration());
        if (byDuration != 0) {
            return byDuration > 0;
        }

        int byStart = longest.startedAt().compareTo(duration.startedAt());
        if (byStart != 0) {
            return byStart > 0;
        }

        return duration.id().compareTo(longest.id()) < 0;
    }
}
