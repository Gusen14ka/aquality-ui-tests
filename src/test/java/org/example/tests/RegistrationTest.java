package org.example.tests;

import org.example.data.TestData;
import org.example.data.TestDataKeys;
import org.example.data.schemas.RegistrationTestSchema;
import org.example.logger.Logger;
import org.example.pageobjects.pages.AvatarPage;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.PersonalDetailsPage;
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
        MainPage mainPage = new MainPage();
        Logger.info(LOG_NAME, "Opening %s".formatted(mainPage.getName()));
        Assert.assertTrue(mainPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(mainPage.getName()));

        mainPage.clickStartLink();
        RegistrationPage registrationPage = new RegistrationPage();
        Logger.info(LOG_NAME, "Switching to %s".formatted(registrationPage.getName()));
        Assert.assertTrue(registrationPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(registrationPage.getName()));


        String credential = RandomUtils.generateCredentialString();
        registrationPage.enterPassword(credential);
        registrationPage.enterEmail(credential);
        registrationPage.enterDomain(credential);

        registrationPage.clickDomainDropBox();
        List<String> options = registrationPage.getDomainDropBoxOptions();
        int numberOfOption = RandomUtils.getRandomInt(0, options.size() - 1);
        registrationPage.clickDomainDropBoxOption(options.get(numberOfOption));
        registrationPage.uncheckAcceptTermsAndConditionsCheckBox();
        registrationPage.clickNextStepButton();

        AvatarPage avatarPage = new AvatarPage();
        Logger.info(LOG_NAME, "Switching to %s".formatted(avatarPage.getName()));
        Assert.assertTrue(avatarPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(avatarPage.getName()));

        RegistrationTestSchema testData = TestData.getInstance()
                .getTestSchema(TestDataKeys.registrationTestKey);

        avatarPage.uploadAvatar(testData.avatarFilePath());
        List<String> interests = new ArrayList<>(avatarPage.getInterestsIdentities());
        avatarPage.unselectAllInterests();
        Collections.shuffle(interests);
        avatarPage.selectInterests(interests.subList(0, testData.countInterestToSelect()));
        avatarPage.clickNextStepButton();


        PersonalDetailsPage personalDetailsPage = new PersonalDetailsPage();
        Logger.info(LOG_NAME, "Switching to %s".formatted(personalDetailsPage.getName()));
        Assert.assertTrue(personalDetailsPage.state().waitForDisplayed(),
                "%s is not displayed".formatted(personalDetailsPage.getName()));
    }
}
