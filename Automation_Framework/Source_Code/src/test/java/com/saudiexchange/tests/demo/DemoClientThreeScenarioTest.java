package com.saudiexchange.tests.demo;

import com.saudiexchange.pages.demo.DemoHomePage;
import com.saudiexchange.pages.demo.DemoMarketWatchPage;
import com.saudiexchange.pages.demo.DemoSearchPage;
import com.saudiexchange.utilities.ExecutionStepReporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Same 3 scenarios as ClientLiveSiteDemoTest (TC01–TC03) on the demo HTML page.
 */
public class DemoClientThreeScenarioTest extends DemoBaseTest {

    @Test(description = "TC01 - Demo HTML homepage verification (same as live web TC01)")
    public void tc01_demoHomepageVerification() {
        ExecutionStepReporter.beginTest(driver, "TC01", "Homepage verification on demo HTML page", 5);

        ExecutionStepReporter.showStep(driver, 1, "Opening Saudi Exchange demo HTML page...");
        Assert.assertTrue(driver.getCurrentUrl().contains("saudi-exchange-demo.html"),
                "URL should load demo HTML page");

        ExecutionStepReporter.showStep(driver, 2, "Checking demo disclaimer banner...");
        DemoHomePage homePage = new DemoHomePage(driver);
        Assert.assertTrue(homePage.isDemoNoticeDisplayed(), "Demo notice banner should be visible");

        ExecutionStepReporter.showStep(driver, 3, "Checking page title and logo...");
        Assert.assertTrue(driver.getTitle().contains("Saudi Exchange Demo"),
                "Page title should contain Saudi Exchange Demo");
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be visible");

        ExecutionStepReporter.showStep(driver, 4, "Verifying main navigation menu...");
        Assert.assertTrue(homePage.isNavigationDisplayed(), "Navigation menu should be visible");

        ExecutionStepReporter.showStep(driver, 5, "Verifying footer section...");
        Assert.assertTrue(homePage.isFooterDisplayed(), "Footer should be visible");

        ExecutionStepReporter.showResult(driver, "TC01 PASSED - Demo homepage verification completed");
    }

    @Test(description = "TC02 - Demo HTML navigation and market data (same as live web TC02)")
    public void tc02_demoNavigationAndMarketData() {
        ExecutionStepReporter.beginTest(driver, "TC02", "Navigation and market data on demo HTML", 6);

        ExecutionStepReporter.showStep(driver, 1, "Loading demo homepage...");
        DemoHomePage homePage = new DemoHomePage(driver);

        ExecutionStepReporter.showStep(driver, 2, "Checking navigation menu...");
        Assert.assertTrue(homePage.isNavigationDisplayed(), "Navigation should be displayed");

        ExecutionStepReporter.showStep(driver, 3, "Opening Markets section...");
        WebElement marketsLink = driver.findElement(By.id("navMarkets"));
        marketsLink.click();

        ExecutionStepReporter.showStep(driver, 4, "Verifying market summary section...");
        Assert.assertTrue(homePage.isMarketSummaryVisible(), "Market summary should be visible");

        ExecutionStepReporter.showStep(driver, 5, "Scrolling to Market Watch table...");
        WebElement marketWatch = driver.findElement(By.id("marketWatch"));
        scrollIntoView(marketWatch);

        ExecutionStepReporter.showStep(driver, 6, "Verifying market watch data...");
        DemoMarketWatchPage marketWatchPage = new DemoMarketWatchPage(driver);
        Assert.assertTrue(marketWatchPage.isMarketTableDisplayed(), "Market table should be visible");
        Assert.assertTrue(marketWatchPage.getRowCount() >= 1, "Market table should have rows");

        ExecutionStepReporter.showResult(driver, "TC02 PASSED - Navigation and market data verified on demo HTML");
    }

    @Test(description = "TC03 - Demo HTML company search (same as live web TC03)")
    public void tc03_demoSearchFlowVerification() {
        ExecutionStepReporter.beginTest(driver, "TC03", "Company search on demo HTML page", 5);

        ExecutionStepReporter.showStep(driver, 1, "Opening company search section...");
        WebElement searchSection = driver.findElement(By.id("companySearch"));
        scrollIntoView(searchSection);

        ExecutionStepReporter.showStep(driver, 2, "Entering company keyword 'SLOG'...");
        DemoSearchPage searchPage = new DemoSearchPage(driver);
        searchPage.search("SLOG");

        ExecutionStepReporter.showStep(driver, 3, "Checking search result panel...");
        Assert.assertTrue(searchPage.isSearchResultVisible(),
                "Search result should be displayed for SLOG expected [true] but found [false]");

        ExecutionStepReporter.showStep(driver, 4, "Validating company details in result...");
        String company = searchPage.getSearchResultCompany();
        Assert.assertTrue(company.toLowerCase().contains("logistics") || company.contains("SLOG"),
                "Search result should show SLOG company details");

        ExecutionStepReporter.showStep(driver, 5, "Confirming search completed on demo page...");
        Assert.assertTrue(driver.getCurrentUrl().contains("saudi-exchange-demo.html"),
                "Browser should remain on demo HTML page");

        ExecutionStepReporter.showResult(driver, "TC03 PASSED - Demo search flow completed successfully");
    }

    private void scrollIntoView(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }
}
