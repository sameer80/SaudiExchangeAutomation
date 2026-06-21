package com.saudiexchange.pages;

import com.saudiexchange.config.AppUrls;
import com.saudiexchange.utilities.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage {

    private static final By LOGO = By.cssSelector("header img[src*='logo'], a img[src*='logo'], img[src*='Desktop%2Blogo']");
    private static final By SEARCH_INPUT = By.cssSelector("#searchQuery, #mobileSearchQuery, input.nav_search_text");
    private static final By SEARCH_BUTTON = By.cssSelector("#searchButton, #mobileSearchButton, button.srchBtn");
    private static final By LANGUAGE_ARABIC = By.xpath("//a[contains(.,'العربية')]");
    private static final By LANGUAGE_ENGLISH = By.xpath("//a[contains(.,'English') or contains(@href,'locale=en')]");
    private static final By MAIN_NAV = By.cssSelector("nav, header nav, .navbar, .mainNavigation");
    private static final By FOOTER = By.cssSelector("footer, .footer, #footer");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLogoDisplayed() {
        List<WebElement> logos = driver.findElements(LOGO);
        return logos.stream().anyMatch(WebElement::isDisplayed);
    }

    public boolean isMainNavigationDisplayed() {
        return isDisplayed(MAIN_NAV) || driver.getPageSource().contains("Our Markets");
    }

    public boolean isMarketDataVisible() {
        return driver.getPageSource().contains("TASI")
                || driver.getPageSource().contains("Market Summary")
                || driver.getPageSource().contains("Main Market");
    }

    public boolean isFooterDisplayed() {
        List<WebElement> footers = driver.findElements(FOOTER);
        if (footers.isEmpty()) {
            return driver.getPageSource().toLowerCase().contains("contact us");
        }
        scrollIntoView(FOOTER);
        return footers.stream().anyMatch(WebElement::isDisplayed);
    }

    public boolean isNewsOrAnnouncementsVisible() {
        return driver.getPageSource().toLowerCase().contains("news")
                || driver.getPageSource().toLowerCase().contains("announcement");
    }

    public HomePage openSearchAndType(String keyword) {
        ensureSearchAvailable();
        WebElement searchInput = findSearchInput();
        setSearchValue(searchInput, keyword == null ? "" : keyword);
        return this;
    }

    public void submitSearch() {
        List<WebElement> buttons = driver.findElements(SEARCH_BUTTON);
        WebElement button = buttons.stream().filter(WebElement::isDisplayed).findFirst()
                .orElse(buttons.isEmpty() ? null : buttons.get(0));

        if (button != null) {
            try {
                button.click();
            } catch (Exception exception) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
            }
        } else {
            findSearchInput().sendKeys(Keys.ENTER);
        }
        WaitUtil.waitForPageReady(driver, explicitWait);
    }

    public void searchFor(String keyword) {
        openSearchAndType(keyword == null || keyword.isBlank() ? " " : keyword);
        submitSearch();
    }

    public void switchToArabic() {
        if (driver.findElements(LANGUAGE_ARABIC).stream().anyMatch(WebElement::isDisplayed)) {
            click(LANGUAGE_ARABIC);
            WaitUtil.waitForPageReady(driver, explicitWait);
        }
    }

    public void switchToEnglish() {
        if (driver.findElements(LANGUAGE_ENGLISH).stream().anyMatch(WebElement::isDisplayed)) {
            click(LANGUAGE_ENGLISH);
            WaitUtil.waitForPageReady(driver, explicitWait);
        }
    }

    public boolean pageContainsText(String text) {
        return driver.getPageSource().toLowerCase().contains(text.toLowerCase());
    }

    private void ensureSearchAvailable() {
        if (!driver.findElements(SEARCH_INPUT).isEmpty()) {
            return;
        }
        driver.get(AppUrls.HOME);
        WaitUtil.waitForPageReady(driver, explicitWait);
        new WebDriverWait(driver, Duration.ofSeconds(explicitWait))
                .until(ExpectedConditions.presenceOfElementLocated(SEARCH_INPUT));
    }

    private WebElement findSearchInput() {
        List<WebElement> inputs = driver.findElements(SEARCH_INPUT);
        if (inputs.isEmpty()) {
            return new WebDriverWait(driver, Duration.ofSeconds(explicitWait))
                    .until(ExpectedConditions.presenceOfElementLocated(SEARCH_INPUT));
        }
        return inputs.stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(inputs.get(0));
    }

    private void setSearchValue(WebElement searchInput, String keyword) {
        if (keyword.contains("'") || keyword.contains("\"") || keyword.contains("\\")) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                    searchInput,
                    keyword
            );
            return;
        }
        try {
            searchInput.clear();
            searchInput.sendKeys(keyword);
        } catch (Exception exception) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value=''; arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                    searchInput,
                    keyword
            );
        }
    }
}
