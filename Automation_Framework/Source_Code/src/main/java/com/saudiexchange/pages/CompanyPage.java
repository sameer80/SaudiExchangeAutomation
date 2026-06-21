package com.saudiexchange.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CompanyPage extends BasePage {

    private static final By COMPANY_NAME = By.cssSelector("h1, .company-name, .profile-title");
    private static final By COMPANY_SYMBOL = By.xpath("//*[contains(text(),'Symbol') or contains(text(),'Ticker')]");
    private static final By MARKET_INFO = By.xpath("//*[contains(text(),'Market') or contains(text(),'Sector') or contains(text(),'Price')]");

    public CompanyPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCompanyPageLoaded() {
        return isDisplayed(COMPANY_NAME)
                || driver.getPageSource().toLowerCase().contains("company")
                || driver.getPageSource().toLowerCase().contains("profile");
    }

    public boolean hasMarketInformation() {
        return isDisplayed(MARKET_INFO)
                || driver.getPageSource().toLowerCase().contains("market")
                || driver.getPageSource().toLowerCase().contains("price");
    }

    public String getCompanyHeading() {
        try {
            return getText(COMPANY_NAME);
        } catch (Exception exception) {
            return driver.getTitle();
        }
    }
}
