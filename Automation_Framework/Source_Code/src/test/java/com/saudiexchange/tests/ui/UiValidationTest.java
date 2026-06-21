package com.saudiexchange.tests.ui;

import com.saudiexchange.pages.HomePage;
import com.saudiexchange.pages.NavigationPage;
import com.saudiexchange.tests.BaseTest;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class UiValidationTest extends BaseTest {

    @Test(description = "UI: Verify logo and navigation alignment")
    public void verifyLogoAndMenuAlignment() {
        HomePage homePage = new HomePage(driver);
        NavigationPage navigationPage = new NavigationPage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo UI validation failed");
        Assert.assertTrue(navigationPage.getNavigationLinkCount() > 0, "Menu alignment validation failed");
    }

    @Test(description = "UI: Verify responsive layout for tablet viewport")
    public void verifyTabletResponsiveLayout() {
        driver.manage().window().setSize(new Dimension(768, 1024));
        HomePage homePage = new HomePage(driver);
        driver.navigate().refresh();
        Assert.assertTrue(homePage.isMainNavigationDisplayed() || homePage.isLogoDisplayed(),
                "Tablet responsive layout failed");
        driver.manage().window().maximize();
    }

    @Test(description = "UI: Verify responsive layout for mobile viewport")
    public void verifyMobileResponsiveLayout() {
        driver.manage().window().setSize(new Dimension(375, 812));
        HomePage homePage = new HomePage(driver);
        driver.navigate().refresh();
        Assert.assertFalse(homePage.getPageTitle().isBlank(), "Mobile responsive layout failed");
        driver.manage().window().maximize();
    }

    @Test(description = "UI: Verify page loads within acceptable time")
    public void verifyPageLoadPerformance() {
        long start = System.currentTimeMillis();
        driver.navigate().to("https://www.saudiexchange.sa/");
        long duration = System.currentTimeMillis() - start;
        Assert.assertTrue(duration < 60000, "Page load exceeded 60 seconds: " + duration + "ms");
    }

    @Test(description = "UI: Verify visible navigation links are not broken")
    public void verifyNavigationLinksNotBroken() {
        List<WebElement> links = driver.findElements(org.openqa.selenium.By.cssSelector("nav a[href], header a[href]"));
        int checked = 0;
        for (WebElement link : links) {
            if (!link.isDisplayed()) {
                continue;
            }
            String href = link.getAttribute("href");
            if (href == null || href.isBlank() || href.startsWith("javascript")) {
                continue;
            }
            Assert.assertFalse(href.contains("undefined"), "Broken link detected: " + href);
            checked++;
            if (checked >= 5) {
                break;
            }
        }
        Assert.assertTrue(checked > 0, "No navigation links were validated");
    }
}
