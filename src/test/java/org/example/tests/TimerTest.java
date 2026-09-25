package org.example.tests;

import org.example.data.TestData;
import org.example.data.TestDataKeys;
import org.example.logger.Logger;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TimerTest extends BaseTest {
    private static final String LOG_NAME = "Timer Test";

    @Test
    public void testTimer() {
        Logger.info(LOG_NAME, "Starting test");
        Logger.info(LOG_NAME, "Opening Main Page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.state().waitForDisplayed(),
                "Main page is not displayed");

        Logger.info(LOG_NAME, "Switching to Registration Page");
        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Assert.assertTrue(registrationPage.state().waitForDisplayed(),
                "Registration page is not displayed");

        String timerValue = registrationPage.getTimerValue();
        Assert.assertEquals(timerValue,
                TestData.getInstance().getTestSchema(TestDataKeys.timerTestKey).timerInitValue(),
                "Timer value is not correct.");
    }
}
