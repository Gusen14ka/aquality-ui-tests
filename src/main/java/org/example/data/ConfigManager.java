package org.example.data;

import lombok.Getter;
import org.example.data.schemas.CustomConfigSchema;
import org.example.utils.JsonUtils;

@Getter
public final class ConfigManager {
    private static final String FILE_NAME = "settings.json";
    private static final String CONFIG_KEY = "/customSettings";

    @Getter
    private static final ConfigManager instance = new ConfigManager();

    private final CustomConfigSchema customConfigSchema =
            JsonUtils.read(FILE_NAME, CONFIG_KEY, CustomConfigSchema.class);

    private ConfigManager() {
    }

}
