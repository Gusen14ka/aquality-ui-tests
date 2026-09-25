package org.example.utils;

import aquality.selenium.core.utilities.ISettingsFile;
import aquality.selenium.core.utilities.JsonSettingsFile;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.logger.Logger;

import java.io.IOException;

public final class JsonUtils {
    private static final String LOG_NAME = "JsonUtils";

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    public static <T> T read(String path, Class<T> clazz) {
        Logger.info(LOG_NAME, "Reading %s".formatted(path));

        try {
            return OBJECT_MAPPER.readValue(
                    ResourceUtils.getResourcePath(path).toFile(),
                    clazz
            );
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Unsuccessful attempt to read data: %s".formatted(path),
                    exception
            );
        }
    }

    public static <T> T read(String path, String key, Class<T> clazz) {
        Logger.info(LOG_NAME, "Reading %s from %s".formatted(key, path));
        ISettingsFile settingsFile = new JsonSettingsFile(path);
        try {
            String json = settingsFile.getValue(key).toString();
            return OBJECT_MAPPER.readValue(json, clazz);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException(
                    "Unsuccessful attempt to read data: %s :%s".formatted(path, key), exception);
        }
    }
}
