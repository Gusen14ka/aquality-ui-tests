package org.example.pageobjects.pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import lombok.Getter;
import org.example.pageobjects.forms.CookiesForm;
import org.example.pageobjects.forms.HelpForm;
import org.example.pageobjects.forms.TimerForm;
import org.openqa.selenium.By;

import java.util.List;
import java.util.stream.Collectors;

public class RegistrationPage extends Form {
    private final ITextBox passwordInput =
            AqualityServices.getElementFactory().getTextBox(
                    By.xpath("//*[@class='login-form__field-row']//input"),
                    "Password");

    private final ITextBox emailInput =
            AqualityServices.getElementFactory().getTextBox(
                    By.xpath("//*[@class='align__cell']//input[contains(@placeholder, 'email')]"),
                    "Email");

    private final ITextBox domainInput =
            AqualityServices.getElementFactory().getTextBox(
                    By.xpath("//*[@class='align__cell']//input[contains(@placeholder, 'Domain')]"),
                    "Domain");

    private final IButton domainDropBoxHeader =
            AqualityServices.getElementFactory().getButton(
                    By.className("dropdown__header"),
                    "Domain dropdown");

    private final By domainDropBoxOptionsLocator = By.xpath("//*[@class='dropdown__list-item']");

    private final ICheckBox acceptTermsAndConditionsCheckBox =
            AqualityServices.getElementFactory().getCheckBox(
                    By.id("accept-terms-conditions"),
                    "Accept terms and conditions",
                    ElementState.EXISTS_IN_ANY_STATE);

    private final ILabel acceptTermsAndConditionsLabel =
            AqualityServices.getElementFactory().getLabel(
                    By.className("checkbox__label"),
                    "Accept terms and conditions");

    private final IButton nextStepButton =
            AqualityServices.getElementFactory().getButton(
                    By.className("button--secondary"),
                    "Next step");

    @Getter
    private final CookiesForm cookiesForm = new CookiesForm();
    @Getter
    private final HelpForm helpForm = new HelpForm();
    @Getter
    private final TimerForm timerForm = new TimerForm();

    public RegistrationPage() {
        super(By.className("login-form"), "Registration page");
    }

    public void enterPassword(String password) {
        passwordInput.clearAndType(password);
    }

    public void enterEmail(String email) {
        emailInput.clearAndType(email);
    }

    public void enterDomain(String domain) {
        domainInput.clearAndType(domain);
    }

    public void clickDomainDropBox() {
        domainDropBoxHeader.click();
    }

    public List<String> getDomainDropBoxOptions() {
        List<IButton> options = AqualityServices.getElementFactory().findElements(
                domainDropBoxOptionsLocator,
                ElementType.BUTTON);
        return options.stream()
                .map(IButton::getText)
                .collect(Collectors.toList());
    }

    public void clickDomainDropBoxOption(String text) {
        List<IButton> options = AqualityServices.getElementFactory().findElements(
                domainDropBoxOptionsLocator,
                ElementType.BUTTON);
        List<IButton> properOptions = options.stream()
                .filter(o -> o.getText().trim().equalsIgnoreCase(text))
                .toList();

        if (properOptions.size() != 1) {
            throw new IllegalArgumentException("The text must define a unique option");
        }

        properOptions.getFirst().click();
    }

    public void uncheckAcceptTermsAndConditionsCheckBox() {
        if (acceptTermsAndConditionsCheckBox.isChecked()) {
            acceptTermsAndConditionsLabel.click();
        }
    }

    public void clickNextStepButton() {
        nextStepButton.click();
    }
}
