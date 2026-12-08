package dataservice;

import dataservice.api.DataService;
import dataservice.cache.CachePolicies;
import dataservice.cache.CachingDataServiceDecorator;
import dataservice.core.InMemoryDataService;
import dataservice.decorator.LoggingDataServiceDecorator;
import dataservice.decorator.MetricsDataServiceDecorator;
import dataservice.decorator.ValidationDataServiceDecorator;
import dataservice.event.DataEvent;
import dataservice.event.ObservableDataServiceDecorator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import static org.junit.jupiter.api.Assertions.*;

class IntegrationTests {
    private List<String> logs;
    private List<String> metrics;
    private List<DataEvent> events;
    private DataService service;

    @BeforeEach
    void setUp() {
        logs = new ArrayList<>();
        metrics = new ArrayList<>();
        events = new ArrayList<>();

        InMemoryDataService storage = new InMemoryDataService();
        CachingDataServiceDecorator cached = new CachingDataServiceDecorator(storage, CachePolicies.presentResultsOnly());
        ObservableDataServiceDecorator observable = new ObservableDataServiceDecorator(cached);
        observable.addListener(events::add);

        AtomicLong clock = new AtomicLong(0);

        service = new ValidationDataServiceDecorator(
                new LoggingDataServiceDecorator(
                        new MetricsDataServiceDecorator(
                                observable,
                                clock::incrementAndGet,
                                (op, time) -> metrics.add(op)
                        ),
                        logs::add
                )
        );
    }

    @Test
    void validSaveProducesOneLogOneMetricOneEvent() {
        service.saveData("Rick", "Morty");

        assertEquals(1, logs.size());
        assertEquals(1, metrics.size());
        assertEquals(1, events.size());
    }

    @Test
    void invalidCallRejectedBeforeAnySideEffects() {
        assertThrows(IllegalArgumentException.class, () -> service.saveData("Expecto Patronum", "   "));
        assertTrue(logs.isEmpty(), "Log mustn't be created");
        assertTrue(metrics.isEmpty(), "Metric mustn't be created");
        assertTrue(events.isEmpty(), "Event mustn't be created");
    }

    @Test
    void successfulDeleteInvalidatesCacheAndPublishesEvent() {
        service.saveData("Engorgio", "Reducio");
        assertTrue(service.findDataByKey("Engorgio").isPresent());
        assertTrue(service.deleteData("Engorgio"));
        assertEquals(2, events.size());
        assertEquals("DELETED", events.get(1).operation().name());
        assertTrue(service.findDataByKey("Engorgio").isEmpty());
    }
}






