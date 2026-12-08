package dataservice;

import dataservice.api.DataService;
import dataservice.core.InMemoryDataService;
import dataservice.decorator.LoggingDataServiceDecorator;
import dataservice.decorator.MetricsDataServiceDecorator;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class LoggingAndDataDecoratorsTests {

    @Test
    void exactLogMessagesForAllOperations() {
        List<String> logs = new ArrayList<>();
        LoggingDataServiceDecorator service = new LoggingDataServiceDecorator(new InMemoryDataService(), logs::add);

        service.saveData("Avada Kedavra", "Expelliarmus");
        service.findDataByKey("Avada Kedavra");
        service.deleteData("Avada Kedavra");

        assertEquals(List.of(
                "save key=Avada Kedavra",
                "find key=Avada Kedavra found=true",
                "delete key=Avada Kedavra deleted=true"
        ), logs);
    }

    @Test
    void noLogAndRethrowOnException() {
        DataService throwing = new ThrowingDataService();
        List<String> logs = new ArrayList<>();
        LoggingDataServiceDecorator service = new LoggingDataServiceDecorator(throwing, logs::add);

        assertThrows(IllegalStateException.class, () -> service.findDataByKey("Expelliarmus"));
        assertTrue(logs.isEmpty(), "No message is sent upon exclusion");
    }

    @Test
    void metricsRecordedForSuccessAndException() {
        long[] ticks = {0L, 67L, 100L, 178L};
        int[] index = {0};
        List<String> metrics = new ArrayList<>();

        MetricsDataServiceDecorator throwingService = new MetricsDataServiceDecorator(
                new ThrowingDataService(),
                () -> ticks[index[0]++],
                (op, time) -> metrics.add(op + ":" + time)
        );

        assertThrows(IllegalStateException.class, () -> throwingService.findDataByKey("Petrificus Totalus"));
        assertEquals(List.of("find:67"), metrics);

        MetricsDataServiceDecorator okService = new MetricsDataServiceDecorator(
                new InMemoryDataService(),
                () -> ticks[index[0]++],
                (op, time) -> metrics.add(op + ":" + time)
        );
        okService.findDataByKey("k");
        assertEquals(List.of("find:67", "find:78"), metrics);
    }

    private static class ThrowingDataService implements DataService {
        @Override
        public Optional<String> findDataByKey(String key) {
            throw new IllegalStateException("error");
        }

        @Override
        public void saveData(String key, String data) {
            throw new IllegalStateException("error");
        }

        @Override
        public boolean deleteData(String key) {
            throw new IllegalStateException("error");
        }
    }

}



















