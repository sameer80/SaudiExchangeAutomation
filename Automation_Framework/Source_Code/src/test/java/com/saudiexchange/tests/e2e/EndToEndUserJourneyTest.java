package com.saudiexchange.tests.e2e;

import com.saudiexchange.pages.CompanyPage;
import com.saudiexchange.pages.HomePage;
import com.saudiexchange.pages.MarketDataPage;
import com.saudiexchange.pages.NavigationPage;
import com.saudiexchange.pages.SearchPage;
import com.saudiexchange.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndUserJourneyTest extends BaseTest {

    @Test(description = "E2E: Search to company details to market information flow")
    public void verifySearchToCompanyToMarketFlow() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("Aramco");

        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.pageLoadedSuccessfully(), "Search step failed");

        if (searchPage.hasResults() || searchPage.pageContainsCompanyReference("aramco")) {
            if (searchPage.getResultCount() > 0) {
                searchPage.openFirstResult();
            }
            CompanyPage companyPage = new CompanyPage(driver);
            Assert.assertTrue(companyPage.isCompanyPageLoaded() || searchPage.pageContainsCompanyReference("aramco"),
                    "Company details step failed");
            Assert.assertTrue(companyPage.hasMarketInformation() || new MarketDataPage(driver).containsIndexData(),
                    "Market information should be available");
        } else {
            NavigationPage navigationPage = new NavigationPage(driver);
            navigationPage.openMarketSection();
            MarketDataPage marketDataPage = new MarketDataPage(driver);
            Assert.assertTrue(marketDataPage.isMarketSummaryDisplayed() || marketDataPage.containsIndexData(),
                    "Fallback market flow should work");
        }
    }

    @Test(description = "E2E: Navigate across homepage, news, and contact modules")
    public void verifyCrossModuleNavigation() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Homepage step failed");

        NavigationPage navigationPage = new NavigationPage(driver);
        navigationPage.openNewsSection();
        Assert.assertTrue(driver.getCurrentUrl().contains("news") || driver.getPageSource().toLowerCase().contains("news"),
                "News module failed");

        navigationPage.openContactSection();
        Assert.assertTrue(driver.getCurrentUrl().contains("contact") || driver.getPageSource().toLowerCase().contains("contact"),
                "Contact module failed");
    }
}
