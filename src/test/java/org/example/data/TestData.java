package org.example.data;

import aquality.selenium.core.utilities.ISettingsFile;
import aquality.selenium.core.utilities.JsonSettingsFile;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import org.example.logger.Logger;

public final class TestData {
    private static final String LOG_NAME = "TestData";

    private static final String FILE_NAME = "testData.json";

    @Getter
    private static final TestData instance = new TestData();

    private final ObjectMapper objectMapper;
    private final ISettingsFile settingsFile;

    private TestData() {
        ISettingsFile settingsFile = new JsonSettingsFile(FILE_NAME);
        this.objectMapper = new ObjectMapper();
        this.settingsFile = settingsFile;
    }

    public <T> T getTestSchema(TestDataKeys<T> key) {
        Logger.info(LOG_NAME, "Loading Test Schema: %s".formatted(key.getKey()));
        try {
            String json = settingsFile.getValue(key.getKey()).toString();
            return objectMapper.readValue(json, key.getClazz());
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Unsuccessful attempt to read test data: %s".formatted(key.getKey()), e);
        }
    }

}
