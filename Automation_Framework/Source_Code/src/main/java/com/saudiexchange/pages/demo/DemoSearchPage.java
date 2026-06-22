package com.saudiexchange.pages.demo;

import com.saudiexchange.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DemoSearchPage extends BasePage {

    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_BUTTON = By.id("searchButton");
    private static final By ERROR_MESSAGE = By.id("errorMessage");
    private static final By SEARCH_RESULT = By.id("searchResult");
    private static final By SEARCH_RESULT_COMPANY = By.id("searchResultCompany");
    private static final By BLANK_SEARCH_TRIGGER = By.id("blankSearchTrigger");

    public DemoSearchPage(WebDriver driver) {
        super(driver);
    }

    public void enterSearchText(String query) {
        type(SEARCH_INPUT, query);
    }

    public void clickSearch() {
        click(SEARCH_BUTTON);
    }

    public void search(String query) {
        enterSearchText(query);
        clickSearch();
    }

    public void triggerBlankSearch() {
        click(BLANK_SEARCH_TRIGGER);
    }

    public boolean isErrorVisible() {
        try {
            return findVisible(ERROR_MESSAGE).isDisplayed()
                    && findVisible(ERROR_MESSAGE).getAttribute("class").contains("visible");
        } catch (Exception exception) {
            return false;
        }
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public boolean isSearchResultVisible() {
        try {
            return findVisible(SEARCH_RESULT).isDisplayed()
                    && findVisible(SEARCH_RESULT).getAttribute("class").contains("visible");
        } catch (Exception exception) {
            return false;
        }
    }

    public String getSearchResultCompany() {
        return getText(SEARCH_RESULT_COMPANY);
    }

    public String getSearchResultSymbol() {
        return getText(By.id("searchResultSymbol"));
    }
}
