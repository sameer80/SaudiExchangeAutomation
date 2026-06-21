package com.saudiexchange.pages;

import com.saudiexchange.config.ConfigReader;
import com.saudiexchange.utilities.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final int explicitWait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.explicitWait = ConfigReader.getInt("explicit.wait", 20);
    }

    protected WebElement findVisible(By locator) {
        return WaitUtil.waitForVisible(driver, locator, explicitWait);
    }

    protected WebElement findClickable(By locator) {
        return WaitUtil.waitForClickable(driver, locator, explicitWait);
    }

    protected List<WebElement> findAllVisible(By locator) {
        return WaitUtil.waitForAllVisible(driver, locator, explicitWait);
    }

    protected void click(By locator) {
        findClickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = findVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return findVisible(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return findVisible(locator).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    protected void scrollIntoView(By locator) {
        WebElement element = findVisible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
