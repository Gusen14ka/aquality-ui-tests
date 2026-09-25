package org.example.data;

import lombok.Getter;

@Getter
public enum Attributes {
    FOR("for");

    private final String value;

    Attributes(String value) {
        this.value = value;
    }
}
