package org.example.tests;

import org.example.pageobjects.forms.CookiesForm;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CookiesFormTest extends BaseTest {
    @Test
    public void testCookiesForm() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.state().isDisplayed(),
                "Main page is not displayed");

        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Assert.assertTrue(registrationPage.state().isDisplayed(),
                "Registration page is not displayed");

        CookiesForm cookiesForm = registrationPage.getCookiesForm();
        Assert.assertTrue(cookiesForm.waitForCookies(),
                "Cookies form did not appear");
        Assert.assertTrue(cookiesForm.state().isDisplayed(),
                "Cookies form is not displayed");

        cookiesForm.acceptCookies();
        Assert.assertFalse(cookiesForm.state().isDisplayed(),
                "Cookies form is still displayed");
    }
}
