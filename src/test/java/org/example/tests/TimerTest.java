package org.example.tests;

import org.example.data.TestData;
import org.example.data.TestDataKeys;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TimerTest extends BaseTest {
    @Test
    public void testTimer() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.state().isDisplayed(),
                "Main page is not displayed");

        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Assert.assertTrue(registrationPage.state().isDisplayed(),
                "Registration page is not displayed");

        String timerValue = registrationPage.getTimerValue();
        Assert.assertEquals(timerValue,
                TestData.getInstance().getTestSchema(TestDataKeys.timerTestKey).timerInitValue(),
                "Timer value is not correct.");
    }
}
