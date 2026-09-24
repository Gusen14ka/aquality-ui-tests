package org.example.data;

import aquality.selenium.core.utilities.ISettingsFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import com.google.inject.name.Named;

public final class TestData {
    private final ObjectMapper objectMapper;
    private final ISettingsFile settingsFile;

    @Inject
    private TestData(ObjectMapper objectMapper,
                     @Named("testData") ISettingsFile settingsFile) {
        this.objectMapper = objectMapper;
        this.settingsFile = settingsFile;
    }

    public <T> T getTimerTestSchema(TestDataKeys<T> key) {
        return objectMapper.convertValue(settingsFile.getValue(key.getKey()), key.getClazz());
    }

}
