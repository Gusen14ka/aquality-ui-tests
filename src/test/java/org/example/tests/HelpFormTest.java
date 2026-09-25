package org.example.tests;

import aquality.selenium.browser.AqualityServices;
import org.example.logger.Logger;
import org.example.pageobjects.forms.HelpForm;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HelpFormTest extends BaseTest {
    private static final String LOG_NAME = "Help Form Test";

    @Test
    public void testHelpForm() {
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

        HelpForm helpForm = registrationPage.getHelpForm();
        Assert.assertTrue(helpForm.state().waitForDisplayed(),
                "Help form is not displayed");

        Logger.info(LOG_NAME, "Closing %s".formatted(helpForm.getName()));
        helpForm.clickSendToBottom();
        Assert.assertTrue(helpForm.state().waitForNotDisplayed(
                        AqualityServices.getConfiguration()
                                .getTimeoutConfiguration().getCondition()),
                "%s is still displayed".formatted(helpForm.getName()));
    }
}
