package dataservice;

import dataservice.api.DataService;
import dataservice.core.InMemoryDataService;
import dataservice.decorator.DataServiceDecorator;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class BasicServiceAndDecoratorTests {

    @Test
    void baseServiceStoresReplacesFindsDeletes() {
        DataService service = new InMemoryDataService();
        assertTrue(service.findDataByKey("Alohomora").isEmpty());
        service.saveData("Alohomora", "Lumos");
        assertEquals(Optional.of("Lumos"), service.findDataByKey("Alohomora"));
        service.saveData("Alohomora", "Expelliarmus");
        assertEquals(Optional.of("Expelliarmus"), service.findDataByKey("Alohomora"));
        assertTrue(service.deleteData("Alohomora"));
        assertTrue(service.findDataByKey("Alohomora").isEmpty());
        assertFalse(service.deleteData("Alohomora"));
    }

    @Test
    void baseServiceAndDecoratorRejectNull() {
        DataService service = new InMemoryDataService();
        assertThrows(NullPointerException.class, () -> service.findDataByKey(null));
        assertThrows(NullPointerException.class, () -> service.saveData(null, "Obliviate"));
        assertThrows(NullPointerException.class, () -> service.saveData("Alohomora", null));
        assertThrows(NullPointerException.class, () -> service.deleteData(null));
        assertThrows(NullPointerException.class, () -> new DummyDecorator(null));
    }

    private static class DummyDecorator extends DataServiceDecorator {
        public DummyDecorator(DataService delegate) {
            super(delegate);
        }

        @Override
        public Optional<String> findDataByKey(String key) {
            return Optional.empty();
        }

        @Override
        public void saveData(String key, String data) {
        }

        @Override
        public boolean deleteData(String key) {
            return false;
        }
    }

}







