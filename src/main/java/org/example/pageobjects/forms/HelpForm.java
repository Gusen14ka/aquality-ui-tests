package org.example.pageobjects.forms;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class HelpForm extends Form {
    private static final By FORM_TITLE_LOCATOR = By.className("help-form__title");

    private final IButton sendToBottomButton =
            AqualityServices.getElementFactory().getButton(
                    By.xpath("//*[@class='help-form__container']//button[contains(@class,'bottom')]"),
                    "Send To Bottom button");

    public HelpForm() {
        super(FORM_TITLE_LOCATOR, "Help Form");
    }

    public void clickSendToBottom() {
        sendToBottomButton.click();
    }
}
