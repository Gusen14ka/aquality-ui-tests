package org.example.data;

import aquality.selenium.core.utilities.ISettingsFile;
import aquality.selenium.core.utilities.JsonSettingsFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;

public final class TestData {
    @Getter
    private static final TestData instance = new TestData();

    private final ObjectMapper objectMapper;
    private final ISettingsFile settingsFile;

    private TestData() {
        ISettingsFile settingsFile = new JsonSettingsFile(FileNames.TEST_DATA.getFileName());
        this.objectMapper = new ObjectMapper();
        this.settingsFile = settingsFile;
    }

    public <T> T getTimerTestSchema(TestDataKeys<T> key) {
        return objectMapper.convertValue(settingsFile.getValue(key.getKey()), key.getClazz());
    }

}
