package com.saudiexchange.tests.regression;

import com.saudiexchange.pages.MarketDataPage;
import com.saudiexchange.pages.NavigationPage;
import com.saudiexchange.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MarketDataRegressionTest extends BaseTest {

    @Test(description = "Regression: Market summary data remains available")
    public void verifyMarketSummaryRegression() {
        NavigationPage navigationPage = new NavigationPage(driver);
        navigationPage.openMarketSummarySection();
        MarketDataPage marketDataPage = new MarketDataPage(driver);
        Assert.assertTrue(marketDataPage.isMarketSummaryDisplayed() || marketDataPage.containsIndexData(),
                "Market summary regression failure");
    }

    @Test(description = "Regression: Market watch section remains accessible")
    public void verifyMarketWatchRegression() {
        MarketDataPage marketDataPage = new MarketDataPage(driver);
        Assert.assertTrue(marketDataPage.isMarketWatchDisplayed() || marketDataPage.containsIndexData(),
                "Market watch regression failure");
    }
}
