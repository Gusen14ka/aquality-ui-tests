package org.example.data;

import lombok.Getter;

@Getter
public enum FileNames {
    APP_SETTINGS("settings.json"),
    TEST_DATA("testdata.json");

    private final String fileName;

    FileNames(String fileName) {
        this.fileName = fileName;
    }

}