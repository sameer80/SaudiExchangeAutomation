package com.saudiexchange.pages.demo;

import com.saudiexchange.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DemoHomePage extends BasePage {

    private static final By LOGO_TEXT = By.id("logoText");
    private static final By MAIN_NAV = By.id("mainNav");
    private static final By LANGUAGE_SWITCH = By.id("languageSwitch");
    private static final By HERO_TITLE = By.id("heroTitle");
    private static final By HERO_CTA = By.id("heroCtaButton");
    private static final By MAIN_INDEX_CARD = By.id("mainIndexCard");
    private static final By MARKET_SUMMARY = By.id("marketSummary");
    private static final By SITE_FOOTER = By.id("siteFooter");
    private static final By DEMO_NOTICE = By.id("demoNotice");

    public DemoHomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isDemoNoticeDisplayed() {
        return isDisplayed(DEMO_NOTICE);
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(LOGO_TEXT);
    }

    public String getLogoText() {
        return getText(LOGO_TEXT);
    }

    public boolean isNavigationDisplayed() {
        return isDisplayed(MAIN_NAV);
    }

    public boolean isHeroVisible() {
        return isDisplayed(HERO_TITLE);
    }

    public boolean isMainIndexCardVisible() {
        return isDisplayed(MAIN_INDEX_CARD);
    }

    public boolean isMarketSummaryVisible() {
        return isDisplayed(MARKET_SUMMARY);
    }

    public boolean isFooterDisplayed() {
        return isDisplayed(SITE_FOOTER);
    }

    public void clickLanguageSwitch() {
        click(LANGUAGE_SWITCH);
    }

    public void clickHeroCta() {
        click(HERO_CTA);
    }
}
