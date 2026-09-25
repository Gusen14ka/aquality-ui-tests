package org.example.pageobjects.forms;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import lombok.Getter;
import org.openqa.selenium.By;

@Getter
public class TimerForm extends Form {
    private static final By TIMER_LOCATOR = By.xpath("//*[contains(@class, 'view__row')]//*[contains(@class, 'timer')]");

    private final ILabel timer =
            AqualityServices.getElementFactory().getLabel(
                    By.xpath("//*[contains(@class,'timer')]"),
                    "Timer"
            );

    public TimerForm() {
        super(TIMER_LOCATOR, "Timer form");
    }

    public String getTimerValue() {
        return timer.getText();
    }
}
