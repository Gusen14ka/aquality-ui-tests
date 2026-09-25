package org.example.tests;

import aquality.selenium.browser.AqualityServices;
import org.example.data.ConfigManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public abstract class BaseTest {
    @BeforeMethod(alwaysRun = true)
    protected void beforeMethod() {
        AqualityServices.getBrowser().goTo(ConfigManager.getInstance().getCustomConfigSchema().baseUrl());
        if (ConfigManager.getInstance().getCustomConfigSchema().maximizeWindow()) {
            AqualityServices.getBrowser().maximize();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void afterTest() {
        if (AqualityServices.isBrowserStarted()) {
            AqualityServices.getBrowser().quit();
        }
    }
}
