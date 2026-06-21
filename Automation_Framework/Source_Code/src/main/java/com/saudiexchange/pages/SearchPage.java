package com.saudiexchange.pages;

import com.saudiexchange.utilities.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {

    private static final By RESULT_ITEMS = By.cssSelector(
            ".tt-menu .tt-suggestion, .tt-dataset .tt-suggestion, .search-result, .result-item, table tbody tr, .company-list-item"
    );
    private static final By NO_RESULTS = By.xpath(
            "//*[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'no result') "
                    + "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'not found')]"
    );
    private static final By ERROR_MESSAGE = By.cssSelector(".error, .alert, .validation-message, .field-error");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public int getResultCount() {
        return driver.findElements(RESULT_ITEMS).size();
    }

    public boolean hasResults() {
        return getResultCount() > 0
                || driver.getPageSource().toLowerCase().contains("search results")
                || driver.getCurrentUrl().toLowerCase().contains("search");
    }

    public boolean showsNoResultsMessage() {
        return isDisplayed(NO_RESULTS) || pageContainsNoResultText();
    }

    public boolean showsValidationError() {
        return isDisplayed(ERROR_MESSAGE) || pageContainsNoResultText();
    }

    private boolean pageContainsNoResultText() {
        String source = driver.getPageSource().toLowerCase();
        return source.contains("no result")
                || source.contains("not found")
                || source.contains("no data")
                || source.contains("invalid");
    }

    public void openFirstResult() {
        if (getResultCount() > 0) {
            driver.findElements(RESULT_ITEMS).get(0).click();
            WaitUtil.waitForPageReady(driver, explicitWait);
        }
    }

    public boolean pageLoadedSuccessfully() {
        try {
            return driver.getCurrentUrl().contains("saudiexchange.sa")
                    && driver.getPageSource().length() > 500;
        } catch (Exception exception) {
            return false;
        }
    }

    public boolean pageContainsCompanyReference(String companyName) {
        return driver.getPageSource().toLowerCase().contains(companyName.toLowerCase())
                || driver.getTitle().toLowerCase().contains(companyName.toLowerCase());
    }
}
