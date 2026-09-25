package org.example.tests;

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
        Logger.info(LOG_NAME, "Opening Main Page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.state().waitForDisplayed(),
                "Main page is not displayed");

        Logger.info(LOG_NAME, "Switching to Registration Page");
        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Assert.assertTrue(registrationPage.state().waitForDisplayed(),
                "Registration page is not displayed");

        HelpForm helpForm = registrationPage.getHelpForm();
        Assert.assertTrue(helpForm.state().waitForDisplayed(),
                "Help form is not displayed");

        Logger.info(LOG_NAME, "Closing Help Form");
        helpForm.sendToBottom();
        Assert.assertFalse(helpForm.state().waitForDisplayed(),
                "Help form is still displayed");
    }
}
