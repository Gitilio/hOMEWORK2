package dataservice;

import dataservice.api.DataService;
import dataservice.decorator.ValidationDataServiceDecorator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ValidationDecoratorTests {

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t\n"})
    void invalidStringsRejectedAndDelegateNotCalled(String input) {
        SpyDataService spy = new SpyDataService();
        ValidationDataServiceDecorator service = new ValidationDataServiceDecorator(spy);

        assertThrows(IllegalArgumentException.class, () -> service.findDataByKey(input));
        assertThrows(IllegalArgumentException.class, () -> service.saveData(input, "Orchideous"));
        assertThrows(IllegalArgumentException.class, () -> service.saveData("Gemino", input));
        assertThrows(IllegalArgumentException.class, () -> service.deleteData(input));

        assertEquals(0, spy.callCount, "Delegate mustn't be called");
    }

    @Test
    void valueLengthBoundaryIsEnforced() {
        SpyDataService spy = new SpyDataService();
        ValidationDataServiceDecorator service = new ValidationDataServiceDecorator(spy);

        service.saveData("Homenum Revelio", "G".repeat(1000));
        assertEquals(1, spy.callCount);

        assertThrows(IllegalArgumentException.class, () -> service.saveData("Homenum Revelio", "G".repeat(1001)));
        assertEquals(1, spy.callCount);
    }

    private static class SpyDataService implements DataService {
        int callCount = 0;

        @Override
        public Optional<String> findDataByKey(String key) {
            callCount++;
            return Optional.empty();
        }

        @Override
        public void saveData(String key, String data) {
            callCount++;
        }

        @Override
        public boolean deleteData(String key) {
            callCount++;
            return false;
        }
    }

}










