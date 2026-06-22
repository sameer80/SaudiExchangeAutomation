package com.saudiexchange.tests.demo;

import com.saudiexchange.pages.demo.DemoHomePage;
import com.saudiexchange.pages.demo.DemoMarketWatchPage;
import com.saudiexchange.pages.demo.DemoNewsPage;
import com.saudiexchange.pages.demo.DemoSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoPageSmokeTest extends DemoBaseTest {

    @Test(description = "Verify Saudi Exchange Demo HTML page loads with valid title")
    public void verifyDemoPageLoads() {
        DemoHomePage homePage = new DemoHomePage(driver);
        Assert.assertTrue(homePage.getPageTitle().contains("Saudi Exchange Demo"),
                "Page title should contain Saudi Exchange Demo");
        Assert.assertTrue(homePage.isDemoNoticeDisplayed(), "Demo disclaimer banner should be visible");
    }

    @Test(description = "Verify logo and navigation menu are displayed")
    public void verifyLogoAndNavigation() {
        DemoHomePage homePage = new DemoHomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be visible");
        Assert.assertTrue(homePage.getLogoText().contains("Saudi Exchange"), "Logo text should match brand");
        Assert.assertTrue(homePage.isNavigationDisplayed(), "Navigation menu should be visible");
    }

    @Test(description = "Verify market summary section and main index card")
    public void verifyMarketSummaryCards() {
        DemoHomePage homePage = new DemoHomePage(driver);
        Assert.assertTrue(homePage.isHeroVisible(), "Hero section should be visible");
        Assert.assertTrue(homePage.isMainIndexCardVisible(), "Main index card should be visible");
        Assert.assertTrue(homePage.isMarketSummaryVisible(), "Market summary section should be visible");
    }

    @Test(description = "Verify valid company search returns result for SLOG")
    public void verifyValidCompanySearch() {
        DemoSearchPage searchPage = new DemoSearchPage(driver);
        searchPage.search("SLOG");
        Assert.assertTrue(searchPage.isSearchResultVisible(), "Search result should be displayed for SLOG");
        Assert.assertTrue(
                searchPage.getSearchResultCompany().toLowerCase().contains("logistics")
                        || searchPage.getSearchResultCompany().contains("SLOG"),
                "Search result should show SLOG company details");
    }

    @Test(description = "Verify market watch table is displayed with rows")
    public void verifyMarketWatchTable() {
        DemoMarketWatchPage marketWatchPage = new DemoMarketWatchPage(driver);
        Assert.assertTrue(marketWatchPage.isMarketTableDisplayed(), "Market table should be visible");
        Assert.assertEquals(marketWatchPage.getHeaderCount(), 6, "Table should have 6 columns");
        Assert.assertTrue(marketWatchPage.getRowCount() >= 5, "Table should have at least 5 rows");
        Assert.assertTrue(marketWatchPage.isRowPresent("rowSLOG"), "SLOG row should exist");
    }

    @Test(description = "Verify news read more opens detail panel")
    public void verifyNewsReadMore() {
        DemoNewsPage newsPage = new DemoNewsPage(driver);
        newsPage.clickReadMoreNews1();
        Assert.assertTrue(newsPage.isNewsDetailVisible(), "News detail panel should be visible");
        Assert.assertFalse(newsPage.getNewsDetailTitle().isBlank(), "News detail title should not be empty");
    }

    @Test(description = "Verify language switch toggles page direction")
    public void verifyLanguageSwitch() {
        DemoHomePage homePage = new DemoHomePage(driver);
        String before = driver.findElement(org.openqa.selenium.By.tagName("html")).getAttribute("dir");
        homePage.clickLanguageSwitch();
        String after = driver.findElement(org.openqa.selenium.By.tagName("html")).getAttribute("dir");
        Assert.assertNotEquals(before, after, "Language switch should change page direction");
    }

    @Test(description = "Verify footer links are displayed")
    public void verifyFooterDisplayed() {
        DemoHomePage homePage = new DemoHomePage(driver);
        Assert.assertTrue(homePage.isFooterDisplayed(), "Footer should be visible");
    }
}
