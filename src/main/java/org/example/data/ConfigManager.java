package org.example.data;

import aquality.selenium.core.utilities.ISettingsFile;
import aquality.selenium.core.utilities.JsonSettingsFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import org.example.data.schemas.CustomConfigSchema;

@Getter
public final class ConfigManager {
    private static final String CONFIG_PATH = "/customSettings/";

    @Getter
    private static final ConfigManager instance = new ConfigManager();

    private final CustomConfigSchema customConfigSchema;

    private ConfigManager() {
        ISettingsFile settingsFile = new JsonSettingsFile(FileNames.APP_SETTINGS.getFileName());
        ObjectMapper objectMapper = new ObjectMapper();
        customConfigSchema = objectMapper.convertValue(settingsFile.getValue(CONFIG_PATH), CustomConfigSchema.class);
    }

}
