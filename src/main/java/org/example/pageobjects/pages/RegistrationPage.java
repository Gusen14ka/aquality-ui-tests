package org.example.pageobjects.pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import lombok.Getter;
import org.example.pageobjects.forms.*;
import org.openqa.selenium.By;

@Getter
public class RegistrationPage extends Form {
    private static final By TIMER_LOCATOR = By.xpath("//*[contains(@class, 'view__row')]//*[contains(@class, 'timer')]");

    private final LoginForm loginForm = new LoginForm();
    private final AvatarForm avatarForm = new AvatarForm();
    private final PersonalDetailsForm personalDetailsForm = new PersonalDetailsForm();
    private final HelpForm helpForm = new HelpForm();
    private final CookiesForm cookiesForm = new CookiesForm();

    private final ILabel timer =
            AqualityServices.getElementFactory().getLabel(
                    By.xpath("//*[contains(@class,'timer')]"),
                    "Timer"
            );

    public RegistrationPage() {
        super(TIMER_LOCATOR, "Registration page");
    }

    public String getTimerValue() {
        return timer.getText();
    }
}
