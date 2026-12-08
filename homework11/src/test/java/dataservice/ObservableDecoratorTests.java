package dataservice;

import dataservice.core.InMemoryDataService;
import dataservice.event.DataEvent;
import dataservice.event.DataOperation;
import dataservice.event.DataServiceListener;
import dataservice.event.ObservableDataServiceDecorator;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ObservableDecoratorTests {

    @Test
    void addRemoveAndDuplicateProtection() {
        ObservableDataServiceDecorator observable = new ObservableDataServiceDecorator(new InMemoryDataService());
        DataServiceListener listener = e -> {
        };

        assertTrue(observable.addListener(listener));
        assertFalse(observable.addListener(listener));
        assertTrue(observable.removeListener(listener));
        assertFalse(observable.removeListener(listener));
    }

    @Test
    void correctEventsForMutationsAndNoEventsForFindOrFailedDelete() {
        ObservableDataServiceDecorator observable = new ObservableDataServiceDecorator(new InMemoryDataService());
        List<DataEvent> events = new ArrayList<>();
        observable.addListener(events::add);

        observable.findDataByKey("Crucio");
        assertTrue(events.isEmpty());

        observable.saveData("Crucio", "Imperio");
        assertEquals(1, events.size());
        assertEquals(DataOperation.SAVED, events.get(0).operation());
        assertEquals(Optional.of("Imperio"), events.get(0).value());

        observable.deleteData("Evanesco");
        assertEquals(1, events.size());

        observable.deleteData("Crucio");
        assertEquals(2, events.size());
        assertEquals(DataOperation.DELETED, events.get(1).operation());
        assertTrue(events.get(1).value().isEmpty());
    }

    @Test
    void notificationOrderAndSnapshotLogic() {
        ObservableDataServiceDecorator observable = new ObservableDataServiceDecorator(new InMemoryDataService());
        List<String> order = new ArrayList<>();

        DataServiceListener second = event -> order.add("Confundo");
        DataServiceListener first = event -> {
            order.add("Diffindo");
            observable.removeListener(second);
        };

        observable.addListener(first);
        observable.addListener(second);

        observable.saveData("Diffindo ", "Sectumsempra");
        assertEquals(List.of("Diffindo", "Confundo"), order);

        observable.saveData("Incarcerous", "Locomotor Mortis");
        assertEquals(List.of("Diffindo", "Confundo", "Diffindo"), order);
    }

}






