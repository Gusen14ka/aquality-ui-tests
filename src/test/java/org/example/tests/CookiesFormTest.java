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
        MainPage mainPage = new MainPage();
        Logger.info(LOG_NAME, "Opening %s".formatted(mainPage.getName()));
        Assert.assertTrue(mainPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(mainPage.getName()));

        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Logger.info(LOG_NAME, "Switching to %s".formatted(registrationPage.getName()));
        Assert.assertTrue(registrationPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(registrationPage.getName()));

        CookiesForm cookiesForm = registrationPage.getCookiesForm();
        Logger.info(LOG_NAME, "Waiting for %s".formatted(cookiesForm.getName()));
        Assert.assertTrue(cookiesForm.state().waitForDisplayed(),
                "%s did not appear".formatted(cookiesForm.getName()));

        Logger.info(LOG_NAME, "Accepting cookies");
        cookiesForm.acceptCookies();
        Assert.assertTrue(cookiesForm.state().waitForNotDisplayed(),
                "%s is still displayed".formatted(cookiesForm.getName()));
    }
}
