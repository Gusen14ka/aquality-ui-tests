package org.example.data;

import lombok.Getter;
import org.example.data.schemas.RegistrationTestSchema;
import org.example.data.schemas.TimerTestSchema;

@Getter
public final class TestDataKeys<T> {
    public static final TestDataKeys<TimerTestSchema> timerTestKey
            = new TestDataKeys<>(Keys.TIMER_TEST_KEY.getKey(), TimerTestSchema.class);

    public static final TestDataKeys<RegistrationTestSchema> registrationTestKey
            = new TestDataKeys<>(Keys.REGISTRATION_TEST_KEY.getKey(), RegistrationTestSchema.class);

    private final String key;
    private final Class<T> clazz;

    private TestDataKeys(String key, Class<T> clazz) {
        this.key = key;
        this.clazz = clazz;
    }

    @Getter
    private enum Keys {
        TIMER_TEST_KEY("/timerTest"),
        REGISTRATION_TEST_KEY("/registrationTest");

        private final String key;

        Keys(final String key) {
            this.key = key;
        }
    }
}
