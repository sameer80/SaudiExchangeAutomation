package com.saudiexchange.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage extends BasePage {

    private static final By CONTACT_HEADING = By.xpath("//*[contains(text(),'Contact') or contains(text(),'Help') or contains(text(),'Support')]");
    private static final By CONTACT_FORM = By.cssSelector("form, .contact-form, input[type='email'], textarea");

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public boolean isContactPageLoaded() {
        return isDisplayed(CONTACT_HEADING)
                || !driver.findElements(CONTACT_FORM).isEmpty()
                || driver.getPageSource().toLowerCase().contains("contact");
    }
}
