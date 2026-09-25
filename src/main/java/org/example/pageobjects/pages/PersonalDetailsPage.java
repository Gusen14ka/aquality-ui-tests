package org.example.pageobjects.pages;

import aquality.selenium.forms.Form;
import lombok.Getter;
import org.example.pageobjects.forms.CookiesForm;
import org.example.pageobjects.forms.HelpForm;
import org.example.pageobjects.forms.TimerForm;
import org.openqa.selenium.By;

public class PersonalDetailsPage extends Form {
    @Getter
    private final CookiesForm cookiesForm = new CookiesForm();
    @Getter
    private final HelpForm helpForm = new HelpForm();
    @Getter
    private final TimerForm timerForm = new TimerForm();

    public PersonalDetailsPage() {
        super(By.className("personal-details__form"), "Personal Details form");
    }
}
