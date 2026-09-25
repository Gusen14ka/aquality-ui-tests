package org.example.tests;

import org.example.data.TestData;
import org.example.data.TestDataKeys;
import org.example.logger.Logger;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.forms.TimerForm;
import org.example.pageobjects.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TimerTest extends BaseTest {
    private static final String LOG_NAME = "Timer Test";

    @Test
    public void testTimer() {
        Logger.info(LOG_NAME, "Starting test");
        MainPage mainPage = new MainPage();
        Logger.info(LOG_NAME, "Opening %s".formatted(mainPage.getName()));
        Assert.assertTrue(mainPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(mainPage.getName()));

        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Logger.info(LOG_NAME, "Switching to %s".formatted(registrationPage.getName()));
        Assert.assertTrue(registrationPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(registrationPage.getName()));

        TimerForm timerForm = registrationPage.getTimerForm();
        Assert.assertTrue(timerForm.state().waitForDisplayed(),
                "%s is not displayed".formatted(timerForm.getName()));

        String timerValue = timerForm.getTimerValue();
        Assert.assertEquals(timerValue,
                TestData.getInstance().getTestSchema(TestDataKeys.timerTestKey).timerInitValue(),
                "Timer value is not correct.");
    }
}
