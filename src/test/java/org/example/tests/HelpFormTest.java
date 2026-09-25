package org.example.tests;

import org.example.pageobjects.forms.HelpForm;
import org.example.pageobjects.pages.RegistrationPage;
import org.example.pageobjects.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HelpFormTest extends BaseTest{
    @Test
    public void testHelpForm(){
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.state().isDisplayed(),
                "Main page is not displayed");

        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Assert.assertTrue(registrationPage.state().isDisplayed(),
                "Registration page is not displayed");

        HelpForm helpForm = registrationPage.getHelpForm();
        Assert.assertTrue(helpForm.state().isDisplayed(),
                "Help form is not displayed");

        helpForm.sendToBottom();
        Assert.assertFalse(helpForm.state().isDisplayed(),
                "Help form is still displayed");
    }
}
