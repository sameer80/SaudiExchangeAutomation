package com.saudiexchange.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewsPage extends BasePage {

    private static final By NEWS_ITEMS = By.cssSelector("article, .news-item, .announcement-item, .news-list li, table tbody tr");
    private static final By NEWS_HEADING = By.xpath("//h1[contains(.,'News') or contains(.,'Announcements')] | //*[contains(@class,'news')]//h1");

    public NewsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isNewsPageLoaded() {
        return isDisplayed(NEWS_HEADING)
                || driver.getPageSource().toLowerCase().contains("news")
                || driver.getPageSource().toLowerCase().contains("announcement");
    }

    public int getNewsItemCount() {
        return driver.findElements(NEWS_ITEMS).size();
    }
}
