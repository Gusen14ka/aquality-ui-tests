package org.example.pageobjects.pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class MainPage extends Form {
    private static final By START_BUTTON_LOCATOR = By.className("start__link");

    private final ILink startLink = AqualityServices.getElementFactory().getLink(
            START_BUTTON_LOCATOR, "Start");

    public MainPage() {
        super(START_BUTTON_LOCATOR, "Main page");
    }

    public void clickStartLink() {
        startLink.click();
    }
}
