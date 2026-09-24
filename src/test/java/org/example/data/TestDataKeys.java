package org.example.data;

import lombok.Getter;
import org.example.data.schemas.TimerTestSchema;

@Getter
public final class TestDataKeys<T> {
    private static final String TIMER_TEST_KEY = "/timerTest/";

    public static final TestDataKeys<TimerTestSchema> timerTestKey
            = new TestDataKeys<>(TIMER_TEST_KEY, TimerTestSchema.class);

    private final String key;
    private final Class<T> clazz;

    private TestDataKeys(String key, Class<T> clazz) {
        this.key = key;
        this.clazz = clazz;
    }
}
