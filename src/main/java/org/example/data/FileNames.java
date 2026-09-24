package org.example.data;

public enum FileNames {
    APP_SETTINGS("settings.json"),
    TEST_DATA("testdata.json");

    private final String fileName;

    FileNames(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }
}