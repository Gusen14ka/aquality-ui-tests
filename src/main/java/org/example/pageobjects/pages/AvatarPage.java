package org.example.pageobjects.pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import lombok.Getter;
import org.example.data.Attributes;
import org.example.pageobjects.forms.CookiesForm;
import org.example.pageobjects.forms.HelpForm;
import org.example.pageobjects.forms.TimerForm;
import org.example.utils.FileDialogUtils;
import org.example.utils.ResourceUtils;
import org.openqa.selenium.By;

import java.util.List;


public class AvatarPage extends Form {
    private final ILabel uploadAvatarLabel =
            AqualityServices.getElementFactory().getLabel(
                    By.className("avatar-and-interests__upload-button"),
                    "Upload Avatar");

    private final By interestLabelsLocator =
            By.xpath(
                    "//*[starts-with(@for, 'interest_')" +
                            " and @for!='interest_selectall'" +
                            " and @for!='interest_unselectall']"
            );

    private final ILabel unselectAllInterestsLabel =
            AqualityServices.getElementFactory().getLabel(
                    By.xpath("//*[@for='interest_unselectall']"),
                    "Unselect All Interests");

    private final IButton nextStepButton =
            AqualityServices.getElementFactory().getButton(
                    By.xpath("//button[@name='button' and contains(text(), 'Next')]"),
                    "Next Step");

    @Getter
    private final CookiesForm cookiesForm = new CookiesForm();
    @Getter
    private final HelpForm helpForm = new HelpForm();
    @Getter
    private final TimerForm timerForm = new TimerForm();

    public AvatarPage() {
        super(By.className("avatar-and-interests__form"), "Avatar And Interests page");
    }

    public void uploadAvatar(String filePath) {
        uploadAvatarLabel.click();
        FileDialogUtils.selectFile(ResourceUtils.getResourcePath(filePath));
    }

    public List<String> getInterestsIdentities() {
        return AqualityServices.getElementFactory()
                .findElements(
                        interestLabelsLocator,
                        ElementType.LABEL
                ).stream()
                .map(el -> el.getAttribute(Attributes.FOR.getValue()))
                .toList();
    }

    public void selectInterests(List<String> interestIdentities) {
        AqualityServices.getElementFactory()
                .findElements(
                        interestLabelsLocator,
                        ElementType.LABEL
                ).stream()
                .filter(el -> interestIdentities.contains(el.getAttribute(Attributes.FOR.getValue())))
                .forEach(el -> {
                    ICheckBox checkBox = el.findChildElement(
                            By.xpath(".//input[@type='checkbox']"),
                            ElementType.CHECKBOX,
                            ElementState.EXISTS_IN_ANY_STATE);

                    if (!checkBox.isChecked()) {
                        el.click();
                    }
                });
    }

    public void unselectAllInterests() {
        unselectAllInterestsLabel.click();
    }

    public void clickNextStepButton() {
        nextStepButton.click();
    }
}
