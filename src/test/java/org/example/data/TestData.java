package org.example.data;

import lombok.Getter;
import org.example.data.schemas.RegistrationTestSchema;
import org.example.data.schemas.TimerTestSchema;
import org.example.utils.JsonUtils;

public final class TestData {
    private static final String TEST_DATA_TEMPLATE = "test-data%s";
    private static final String REGISTRATION_TEST_PATH = String.format(TEST_DATA_TEMPLATE, "/registrationTest.json");
    private static final String TIMER_TEST_PATH = String.format(TEST_DATA_TEMPLATE, "/timerTest.json");

    @Getter
    private static final TestData instance = new TestData();

    @Getter(lazy = true)
    private final RegistrationTestSchema registrationTestSchema =
            JsonUtils.read(REGISTRATION_TEST_PATH, RegistrationTestSchema.class);

    @Getter(lazy = true)
    private final TimerTestSchema timerTestSchema =
            JsonUtils.read(TIMER_TEST_PATH, TimerTestSchema.class);


    private TestData() {
    }
}
