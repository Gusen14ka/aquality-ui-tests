package org.example.tests;

import org.example.data.TestData;
import org.example.data.TestDataKeys;
import org.example.data.schemas.RegistrationTestSchema;
import org.example.logger.Logger;
import org.example.pageobjects.forms.AvatarForm;
import org.example.pageobjects.forms.LoginForm;
import org.example.pageobjects.forms.PersonalDetailsForm;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.RegistrationPage;
import org.example.utils.RandomUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistrationTest extends BaseTest {
    private static final String LOG_NAME = "Registration Test";

    @Test
    public void registrationTest() {
        Logger.info(LOG_NAME, "Starting test");
        Logger.info(LOG_NAME, "Opening Main Page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.state().waitForDisplayed(),
                "Main page is not displayed");

        Logger.info(LOG_NAME, "Switching to Registration Page");
        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Assert.assertTrue(registrationPage.state().waitForDisplayed(),
                "Registration page is not displayed");

        LoginForm loginForm = registrationPage.getLoginForm();
        Assert.assertTrue(loginForm.state().waitForDisplayed(),
                "Login form is not displayed");

        String credential = RandomUtils.generateCredentialString();
        loginForm.enterPassword(credential);
        loginForm.enterEmail(credential);
        loginForm.enterDomain(credential);

        loginForm.clickDomainDropBox();
        List<String> options = loginForm.getDomainDropBoxOptions();
        int numberOfOption = RandomUtils.getRandomInt(0, options.size() - 1);
        loginForm.clickDomainDropBoxOption(options.get(numberOfOption));
        loginForm.uncheckAcceptTermsAndConditionsCheckBox();
        loginForm.clickNextStepButton();

        Logger.info(LOG_NAME, "Switching to Avatar and Interests Form");
        AvatarForm avatarForm = registrationPage.getAvatarForm();
        Assert.assertTrue(avatarForm.state().waitForDisplayed(),
                "Avatar form is not displayed");

        RegistrationTestSchema testData = TestData.getInstance()
                .getTestSchema(TestDataKeys.registrationTestKey);

        avatarForm.uploadAvatar(testData.avatarFilePath());
        List<String> interests = new ArrayList<>(avatarForm.getInterestsIdentities());
        avatarForm.unselectAllInterests();
        Collections.shuffle(interests);
        avatarForm.selectInterests(interests.subList(0, testData.countInterestToSelect()));
        avatarForm.clickNextStepButton();

        Logger.info(LOG_NAME, "Switching to Personal Details Form");
        PersonalDetailsForm personalDetailsForm = registrationPage.getPersonalDetailsForm();
        Assert.assertTrue(personalDetailsForm.state().waitForDisplayed(),
                "PersonalDetails form is not displayed");

    }
}
