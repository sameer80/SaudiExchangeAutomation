package com.saudiexchange.pages.demo;

import com.saudiexchange.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DemoMarketWatchPage extends BasePage {

    private static final By MARKET_TABLE = By.id("marketTable");
    private static final By TABLE_ROWS = By.cssSelector("#marketTableBody tr");
    private static final By TABLE_HEADERS = By.cssSelector("#marketTable thead th");

    public DemoMarketWatchPage(WebDriver driver) {
        super(driver);
    }

    public boolean isMarketTableDisplayed() {
        return isDisplayed(MARKET_TABLE);
    }

    public int getRowCount() {
        return findAllVisible(TABLE_ROWS).size();
    }

    public int getHeaderCount() {
        return findAllVisible(TABLE_HEADERS).size();
    }

    public boolean isRowPresent(String rowId) {
        return isDisplayed(By.id(rowId));
    }

    public List<WebElement> getRows() {
        return findAllVisible(TABLE_ROWS);
    }
}
