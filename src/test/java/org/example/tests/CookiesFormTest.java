package org.example.tests;

import org.example.logger.Logger;
import org.example.pageobjects.forms.CookiesForm;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CookiesFormTest extends BaseTest {
    private static final String LOG_NAME = "Cookies Form Test";

    @Test
    public void testCookiesForm() {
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

        CookiesForm cookiesForm = registrationPage.getCookiesForm();
        Logger.info(LOG_NAME, "Waiting for cookies form");
        Assert.assertTrue(cookiesForm.waitForCookies(),
                "Cookies form did not appear");
        Assert.assertTrue(cookiesForm.state().waitForDisplayed(),
                "Cookies form is not displayed");

        Logger.info(LOG_NAME, "Accepting cookies");
        cookiesForm.acceptCookies();
        Assert.assertFalse(cookiesForm.state().waitForDisplayed(),
                "Cookies form is still displayed");
    }
}
