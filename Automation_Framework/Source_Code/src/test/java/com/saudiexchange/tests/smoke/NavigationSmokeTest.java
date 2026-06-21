package com.saudiexchange.tests.smoke;

import com.saudiexchange.pages.HomePage;
import com.saudiexchange.pages.NavigationPage;
import com.saudiexchange.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationSmokeTest extends BaseTest {

    @Test(description = "Verify main navigation menu is displayed")
    public void verifyMainNavigationDisplayed() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isMainNavigationDisplayed(), "Main navigation should be visible");
    }

    @Test(description = "Verify navigation links are available")
    public void verifyNavigationLinksAvailable() {
        NavigationPage navigationPage = new NavigationPage(driver);
        Assert.assertTrue(navigationPage.getNavigationLinkCount() > 0, "Navigation should contain links");
    }
}
