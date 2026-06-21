package com.saudiexchange.tests.regression;

import com.saudiexchange.pages.HomePage;
import com.saudiexchange.pages.MarketDataPage;
import com.saudiexchange.pages.NavigationPage;
import com.saudiexchange.pages.SearchPage;
import com.saudiexchange.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CriticalFlowRegressionTest extends BaseTest {

    @Test(description = "Regression: Homepage critical elements remain stable")
    public void verifyHomepageCriticalElements() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo regression failure");
        Assert.assertTrue(homePage.isMarketDataVisible(), "Market data regression failure");
        Assert.assertTrue(homePage.isMainNavigationDisplayed(), "Navigation regression failure");
    }

    @Test(description = "Regression: Navigation across major modules")
    public void verifyMajorModuleNavigation() {
        NavigationPage navigationPage = new NavigationPage(driver);
        Assert.assertTrue(navigationPage.getNavigationLinkCount() > 5, "Navigation links regression failure");
    }
}
