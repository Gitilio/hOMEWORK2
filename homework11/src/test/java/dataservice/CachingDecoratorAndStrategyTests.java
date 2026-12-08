package dataservice;

import dataservice.api.DataService;
import dataservice.cache.CachePolicies;
import dataservice.cache.CachingDataServiceDecorator;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CachingDecoratorAndStrategyTests {

    @Test
    void firstFindDelegatesSecondUsesCache() {
        SpyDataService delegate = new SpyDataService();
        delegate.storage.put("Nox", "Incendio");
        CachingDataServiceDecorator service = new CachingDataServiceDecorator(delegate, CachePolicies.presentResultsOnly());

        assertEquals(Optional.of("Incendio"), service.findDataByKey("Nox"));
        assertEquals(1, delegate.findCalls);
        assertEquals(Optional.of("Incendio"), service.findDataByKey("Nox"));
        assertEquals(1, delegate.findCalls);
    }

    @Test
    void presentResultsOnlyDoesNotCacheEmptyButAllResultsDoes() {
        SpyDataService delegate = new SpyDataService();
        CachingDataServiceDecorator presentService = new CachingDataServiceDecorator(delegate, CachePolicies.presentResultsOnly());

        presentService.findDataByKey("Evanesco");
        presentService.findDataByKey("Evanesco");
        assertEquals(2, delegate.findCalls);

        SpyDataService delegate2 = new SpyDataService();
        CachingDataServiceDecorator allService = new CachingDataServiceDecorator(delegate2, CachePolicies.allResults());

        allService.findDataByKey("Evanesco");
        allService.findDataByKey("Evanesco");
        assertEquals(1, delegate2.findCalls);
    }

    @Test
    void saveUpdatesCacheAndDeleteInvalidatesIt() {
        SpyDataService delegate = new SpyDataService();
        CachingDataServiceDecorator service = new CachingDataServiceDecorator(delegate, CachePolicies.presentResultsOnly());

        service.findDataByKey("Silencio");
        assertEquals(1, delegate.findCalls);
        service.saveData("Silencio", "Reducto");
        assertEquals(Optional.of("Reducto"), service.findDataByKey("Silencio"));
        assertEquals(1, delegate.findCalls);
        service.deleteData("Silencio");
        assertTrue(service.findDataByKey("Silencio").isEmpty());
        assertEquals(2, delegate.findCalls);
    }

    @Test
    void failedMutationsKeepPreviousCacheContent() {
        SpyDataService delegate = new SpyDataService();
        CachingDataServiceDecorator service = new CachingDataServiceDecorator(delegate, CachePolicies.presentResultsOnly());

        service.saveData("Wingardium Leviosa", "Reparo");
        assertEquals(Optional.of("Reparo"), service.findDataByKey("Wingardium Leviosa"));
        delegate.throwOnMutation = true;
        assertThrows(IllegalStateException.class, () -> service.saveData("Wingardium Leviosa", "LavaLavaDubDub"));
        assertEquals(Optional.of("Reparo"), service.findDataByKey("Wingardium Leviosa"));
        assertThrows(IllegalStateException.class, () -> service.deleteData("Wingardium Leviosa"));
        assertEquals(Optional.of("Reparo"), service.findDataByKey("Wingardium Leviosa"));
    }

    private static class SpyDataService implements DataService {
        final Map<String, String> storage = new HashMap<>();
        int findCalls = 0;
        boolean throwOnMutation = false;

        @Override
        public Optional<String> findDataByKey(String key) {
            findCalls++;
            return Optional.ofNullable(storage.get(key));
        }

        @Override
        public void saveData(String key, String data) {
            if (throwOnMutation) throw new IllegalStateException();
            storage.put(key, data);
        }

        @Override
        public boolean deleteData(String key) {
            if (throwOnMutation) throw new IllegalStateException();
            return storage.remove(key) != null;
        }
    }

}





