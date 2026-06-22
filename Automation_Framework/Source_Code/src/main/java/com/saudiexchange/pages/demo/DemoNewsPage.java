package com.saudiexchange.pages.demo;

import com.saudiexchange.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DemoNewsPage extends BasePage {

    private static final By READ_MORE_NEWS_1 = By.id("readMoreNews1");
    private static final By NEWS_DETAIL_PANEL = By.id("newsDetailPanel");
    private static final By NEWS_DETAIL_TITLE = By.id("newsDetailTitle");

    public DemoNewsPage(WebDriver driver) {
        super(driver);
    }

    public void clickReadMoreNews1() {
        scrollIntoView(READ_MORE_NEWS_1);
        click(READ_MORE_NEWS_1);
    }

    public boolean isNewsDetailVisible() {
        try {
            return findVisible(NEWS_DETAIL_PANEL).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    public String getNewsDetailTitle() {
        return getText(NEWS_DETAIL_TITLE);
    }
}
