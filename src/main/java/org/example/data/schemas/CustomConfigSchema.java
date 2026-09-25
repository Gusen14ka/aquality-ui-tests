package org.example.data.schemas;

public record CustomConfigSchema(
        String baseUrl,
        int randomStringLength,
        int randomIntMin,
        int randomIntMax,
        boolean maximizeWindow,
        int robotTimeout) {

}
