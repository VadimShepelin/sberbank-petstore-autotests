package io.github.vadimshepelin.ui.steps;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.vadimshepelin.config.Config;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Выполняется до и после каждого сценария.
 */
public class Hooks {

    @Before
    public void setUp() {
        Configuration.browserCapabilities = new ChromeOptions().addArguments(Config.BROWSER_ARGS);
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @After
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
