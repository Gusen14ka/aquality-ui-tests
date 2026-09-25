package org.example.data;

import aquality.selenium.core.utilities.ISettingsFile;
import aquality.selenium.core.utilities.JsonSettingsFile;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import org.example.data.schemas.CustomConfigSchema;
import org.example.logger.Logger;

@Getter
public final class ConfigManager {
    private static final String LOG_NAME = "ConfigManager";

    private static final String FILE_NAME = "settings.json";
    private static final String CONFIG_PATH = "/customSettings";

    @Getter
    private static final ConfigManager instance = new ConfigManager();

    private final CustomConfigSchema customConfigSchema;

    private ConfigManager() {
        Logger.info(LOG_NAME, "Loading Custom Config");
        ISettingsFile settingsFile = new JsonSettingsFile(FILE_NAME);
        try {
            String json = settingsFile.getValue(CONFIG_PATH).toString();
            ObjectMapper objectMapper = new ObjectMapper();
            customConfigSchema = objectMapper.readValue(json, CustomConfigSchema.class);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Не удалось прочитать customSettings", e);
        }
    }

}
