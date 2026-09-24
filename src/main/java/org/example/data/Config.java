package org.example.data;

import aquality.selenium.core.utilities.ISettingsFile;
import com.google.inject.Inject;
import lombok.Getter;

@Getter
public final class Config {
    private static final String CONFIG_PATH = "/customSettings/%s";

    private String baseUrl;
    private String testDataPath;
    private int passwordLength;
    private int randomIntMin;
    private int randomIntMax;
    private boolean maximizeWindow;

    @Inject
    private Config(ISettingsFile settingsFile) {
        this.baseUrl = getStringValue(settingsFile, Keys.BASE_URL);
        this.testDataPath = getStringValue(settingsFile, Keys.TEST_DATA_PATH);
        this.passwordLength = getIntValue(settingsFile, Keys.PASSWORD_LENGTH);
        this.randomIntMin = getIntValue(settingsFile, Keys.RANDOM_INT_MIN);
        this.randomIntMax = getIntValue(settingsFile, Keys.RANDOM_INT_MAX);
        this.maximizeWindow = Boolean.getBoolean(getStringValue(settingsFile, Keys.MAXIMIZE_WINDOW));
    }

    private Object getValue(ISettingsFile settingsFile, Keys key) {
        return settingsFile.getValue(CONFIG_PATH.formatted(key.getKey()));
    }

    private int getIntValue(ISettingsFile settingsFile, Keys key){
        return Integer.parseInt(getStringValue(settingsFile, key));
    }

    private String getStringValue(ISettingsFile settingsFile, Keys key){
        return getValue(settingsFile, key).toString();
    }

    private enum Keys {
        BASE_URL("baseUrl"),
        PASSWORD_LENGTH("passwordLength"),
        RANDOM_INT_MIN("randomIntMin"),
        RANDOM_INT_MAX("randomIntMax"),
        TEST_DATA_PATH("testDataPath"),
        MAXIMIZE_WINDOW("maximizeWindow");

        private String key;

        Keys(String key) {
            this.key = key;
        }

        private String getKey() {
            return key;
        }
    }
}
