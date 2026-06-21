package com.saudiexchange.tests.regression;

import com.saudiexchange.pages.HomePage;
import com.saudiexchange.pages.SearchPage;
import com.saudiexchange.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchRegressionTest extends BaseTest {

    @Test(description = "Regression: Valid search flow remains functional")
    public void verifySearchRegression() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("SABIC");
        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.pageLoadedSuccessfully() || searchPage.pageContainsCompanyReference("sabic"),
                "Search regression failure");
    }

    @Test(description = "Regression: Empty search remains stable")
    public void verifyEmptySearchRegression() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor(" ");
        Assert.assertTrue(homePage.isLogoDisplayed(), "Empty search regression failure");
    }
}
