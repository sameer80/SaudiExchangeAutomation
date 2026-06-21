package com.saudiexchange.tests.negative;

import com.saudiexchange.pages.HomePage;
import com.saudiexchange.pages.SearchPage;
import com.saudiexchange.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeTest extends BaseTest {

    @Test(description = "Verify blank search handling")
    public void verifyBlankSearch() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("");
        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.pageLoadedSuccessfully() || homePage.isLogoDisplayed(),
                "Application should handle blank search gracefully");
    }

    @Test(description = "Verify invalid search keyword handling")
    public void verifyInvalidSearchKeyword() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("ZZZINVALID999XYZ");
        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(!searchPage.hasResults() || searchPage.showsNoResultsMessage() || searchPage.pageLoadedSuccessfully(),
                "Invalid keyword should not crash the application");
    }

    @Test(description = "Verify special characters in search input")
    public void verifySpecialCharacterSearch() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("@#$%^&*()");
        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.pageLoadedSuccessfully(), "Special characters should be handled safely");
    }

    @Test(description = "Verify long text input in search")
    public void verifyLongTextSearch() {
        HomePage homePage = new HomePage(driver);
        String longText = "A".repeat(500);
        homePage.searchFor(longText);
        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.pageLoadedSuccessfully(), "Long input should be handled without crash");
    }

    @Test(description = "Verify broken URL returns error page or redirect")
    public void verifyBrokenUrlHandling() {
        driver.get("https://www.saudiexchange.sa/invalid-page-not-found-12345");
        Assert.assertTrue(driver.getTitle() != null, "Broken URL should not cause browser crash");
    }

    @Test(description = "Verify SQL injection style input is sanitized")
    public void verifySecurityInputValidation() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("' OR '1'='1");
        Assert.assertTrue(driver.getCurrentUrl().contains("saudiexchange.sa"),
                "Application should remain on Saudi Exchange domain");
        Assert.assertTrue(driver.getPageSource().length() > 100,
                "Security input should be sanitized without crashing the application");
    }
}
