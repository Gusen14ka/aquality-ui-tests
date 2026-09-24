package org.example.tests;

import aquality.selenium.browser.AqualityServices;
import org.example.data.Config;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public abstract class BaseTest {
    @BeforeMethod
    protected void beforeMethod() {
        AqualityServices.getBrowser().goTo(AqualityServices.get(Config.class).getBaseUrl());
        if (AqualityServices.get(Config.class).isMaximizeWindow()){
            AqualityServices.getBrowser().maximize();
        }
    }

    @AfterMethod
    public void afterTest() {
        if (AqualityServices.isBrowserStarted()) {
            AqualityServices.getBrowser().quit();
        }
    }
}
