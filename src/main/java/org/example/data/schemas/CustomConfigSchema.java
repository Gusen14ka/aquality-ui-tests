package org.example.data.schemas;

public record CustomConfigSchema(
        String baseUrl,
        String testDataPath,
        int passwordLength,
        int randomIntMin,
        int randomIntMax,
        boolean maximizeWindow) {

}
