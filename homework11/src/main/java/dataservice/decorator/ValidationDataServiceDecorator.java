package dataservice.decorator;

import dataservice.api.DataService;

import java.util.Objects;
import java.util.Optional;

public final class ValidationDataServiceDecorator extends DataServiceDecorator {
    private static final int MAX_VALUE_LENGTH = 1000;

    public ValidationDataServiceDecorator(DataService delegate) {
        super(delegate);
    }

    @Override
    public Optional<String> findDataByKey(String key) {
        validateKey(key);
        return delegate.findDataByKey(key);
    }

    @Override
    public void saveData(String key, String data) {
        validateKey(key);
        validateValue(data);
        delegate.saveData(key, data);
    }

    @Override
    public boolean deleteData(String key) {
        validateKey(key);
        return delegate.deleteData(key);
    }

    private static void validateKey(String key) {
        Objects.requireNonNull(key, "key");
        if (key.isBlank()) {
            throw new IllegalArgumentException("key musn't be blank");
        }
    }

    private static void validateValue(String data) {
        Objects.requireNonNull(data, "data");
        if (data.isBlank()) {
            throw new IllegalArgumentException("data musn't be blank");
        }
        if (data.length() > MAX_VALUE_LENGTH) {
            throw new IllegalArgumentException("data length musn't exceed " + MAX_VALUE_LENGTH);
        }
    }

}





