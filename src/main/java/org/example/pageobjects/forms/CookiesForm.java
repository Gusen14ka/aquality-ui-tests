package org.example.pageobjects.forms;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

public class CookiesForm extends Form {
    private static final By FORM_IDENTITY_LOCATOR = By.className("cookies");

    private final IButton acceptCookiesButton =
            AqualityServices.getElementFactory().getButton(
                    By.xpath("//*[@class='cookies']//button[contains(text(), 'no')]"),
                    "AcceptCookies");

    private final ILabel formContainer =
            AqualityServices.getElementFactory().getLabel(
                    FORM_IDENTITY_LOCATOR,
                    "Form Container");

    public CookiesForm() {
        super(FORM_IDENTITY_LOCATOR, "Cookies Form");
    }

    public void acceptCookies() {
        acceptCookiesButton.click();
        formContainer.state().waitForNotDisplayed();
    }

    public boolean waitForCookies() {
        try {
            formContainer.state().waitForDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
        return true;
    }
}
