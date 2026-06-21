package com.saudiexchange.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MarketDataPage extends BasePage {

    private static final By MARKET_SUMMARY = By.xpath("//*[contains(text(),'Market Summary') or contains(text(),'TASI')]");
    private static final By MARKET_WATCH = By.xpath("//*[contains(text(),'Market Watch') or contains(text(),'Main Market')]");
    private static final By INDEX_VALUES = By.cssSelector(".index-value, .market-index, [class*='tasi'], [class*='index']");

    public MarketDataPage(WebDriver driver) {
        super(driver);
    }

    public boolean isMarketSummaryDisplayed() {
        return isDisplayed(MARKET_SUMMARY)
                || driver.getPageSource().contains("TASI")
                || driver.getPageSource().contains("Market Summary");
    }

    public boolean isMarketWatchDisplayed() {
        return isDisplayed(MARKET_WATCH)
                || driver.getPageSource().contains("Market Watch")
                || driver.getPageSource().contains("Main Market");
    }

    public boolean containsIndexData() {
        return !driver.findElements(INDEX_VALUES).isEmpty()
                || driver.getPageSource().matches(".*\\d{1,3}(,\\d{3})*\\.\\d{2}.*");
    }
}
