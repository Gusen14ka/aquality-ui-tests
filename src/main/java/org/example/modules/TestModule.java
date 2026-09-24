package org.example.modules;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import aquality.selenium.browser.BrowserModule;
import aquality.selenium.core.utilities.ISettingsFile;
import aquality.selenium.core.utilities.JsonSettingsFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Provider;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import org.example.data.Config;
import org.example.data.TestData;

public class TestModule extends BrowserModule {
    public TestModule(Provider<Browser> applicationProvider) {
        super(applicationProvider);
    }

    @Override
    public void configure() {
        super.configure();
        bind(Config.class).in(Singleton.class);
        bind(TestData.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    public ObjectMapper provideObjectMapper() {
        return new ObjectMapper();
    }

    @Provides
    @Named("testData")
    @Singleton
    public ISettingsFile provideSettingsFile() {
        return new JsonSettingsFile(AqualityServices.get(Config.class).getTestDataPath());
    }
}
