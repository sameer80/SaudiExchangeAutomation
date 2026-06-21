package com.saudiexchange.tests;

import com.saudiexchange.config.ConfigReader;
import com.saudiexchange.utilities.DriverFactory;
import com.saudiexchange.utilities.WaitUtil;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get(com.saudiexchange.config.AppUrls.HOME);
        WaitUtil.waitForPageReady(driver, ConfigReader.getInt("explicit.wait", 20));
        acceptCookiesIfPresent();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected void acceptCookiesIfPresent() {
        try {
            driver.findElements(org.openqa.selenium.By.cssSelector("button#onetrust-accept-btn-handler, .accept-cookies, [aria-label*='Accept']"))
                    .stream()
                    .filter(org.openqa.selenium.WebElement::isDisplayed)
                    .findFirst()
                    .ifPresent(org.openqa.selenium.WebElement::click);
        } catch (Exception ignored) {
            // Cookie banner may not appear on every run.
        }
    }
}
