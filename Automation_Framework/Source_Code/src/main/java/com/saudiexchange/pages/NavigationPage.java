package com.saudiexchange.pages;

import com.saudiexchange.config.AppUrls;
import com.saudiexchange.utilities.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class NavigationPage extends BasePage {

    private static final By NAV_LINKS = By.cssSelector("nav a, header a, .mainNavigation a, .navbar a");

    public NavigationPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getVisibleNavigationLabels() {
        List<String> labels = new ArrayList<>();
        for (WebElement link : driver.findElements(NAV_LINKS)) {
            if (link.isDisplayed()) {
                String text = link.getText().trim();
                if (!text.isBlank()) {
                    labels.add(text);
                }
            }
        }
        return labels;
    }

    public void openMarketSection() {
        driver.get(AppUrls.MAIN_MARKET);
        WaitUtil.waitForPageReady(driver, explicitWait);
    }

    public void openMarketSummarySection() {
        driver.get(AppUrls.MARKET_SUMMARY);
        WaitUtil.waitForPageReady(driver, explicitWait);
    }

    public void openNewsSection() {
        driver.get(AppUrls.MARKET_NEWS);
        WaitUtil.waitForPageReady(driver, explicitWait);
    }

    public void openAnnouncementsSection() {
        driver.get(AppUrls.ANNOUNCEMENTS);
        WaitUtil.waitForPageReady(driver, explicitWait);
    }

    public void openContactSection() {
        driver.get(AppUrls.CONTACT);
        WaitUtil.waitForPageReady(driver, explicitWait);
    }

    public void clickLinkContaining(String text) {
        By locator = By.xpath("//a[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + text.toLowerCase() + "')]");
        driver.findElements(locator).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .ifPresentOrElse(link -> {
                    String href = link.getAttribute("href");
                    if (href != null && !href.isBlank() && !href.startsWith("javascript")) {
                        driver.get(href);
                    } else {
                        link.click();
                    }
                    WaitUtil.waitForPageReady(driver, explicitWait);
                }, () -> navigateByKeyword(text));
    }

    private void navigateByKeyword(String text) {
        switch (text.toLowerCase()) {
            case "market" -> openMarketSection();
            case "news" -> openNewsSection();
            case "announcement" -> openAnnouncementsSection();
            case "contact" -> openContactSection();
            default -> driver.get(AppUrls.HOME);
        }
    }

    public int getNavigationLinkCount() {
        return (int) driver.findElements(NAV_LINKS).stream().filter(WebElement::isDisplayed).count();
    }
}
