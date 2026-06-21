package com.saudiexchange.tests.smoke;

import com.saudiexchange.pages.HomePage;
import com.saudiexchange.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageSmokeTest extends BaseTest {

    @Test(description = "Verify Saudi Exchange homepage loads with valid title and URL")
    public void verifyHomepageLoads() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.getCurrentUrl().contains("saudiexchange.sa"), "Homepage URL is incorrect");
        Assert.assertFalse(homePage.getPageTitle().isBlank(), "Page title should not be empty");
    }

    @Test(description = "Verify logo is displayed on homepage")
    public void verifyLogoDisplayed() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be visible on homepage");
    }

    @Test(description = "Verify market data section is visible on homepage")
    public void verifyMarketDataVisible() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isMarketDataVisible(), "Market data should be visible");
    }

    @Test(description = "Verify footer is displayed on homepage")
    public void verifyFooterDisplayed() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isFooterDisplayed(), "Footer should be visible");
    }
}
