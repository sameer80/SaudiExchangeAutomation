package com.saudiexchange.tests.demo;

import com.saudiexchange.config.ConfigReader;
import com.saudiexchange.config.DemoUrls;
import com.saudiexchange.utilities.DriverFactory;
import com.saudiexchange.utilities.WaitUtil;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class DemoBaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get(DemoUrls.getDemoPageUrl());
        WaitUtil.waitForPageReady(driver, ConfigReader.getInt("explicit.wait", 20));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
