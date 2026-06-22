package com.saudiexchange.tests.demo;

import com.saudiexchange.pages.demo.DemoSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoPageNegativeTest extends DemoBaseTest {

    @Test(description = "Verify blank search shows validation error")
    public void verifyBlankSearchShowsError() {
        DemoSearchPage searchPage = new DemoSearchPage(driver);
        searchPage.triggerBlankSearch();
        Assert.assertTrue(searchPage.isErrorVisible(), "Error message should appear for blank search");
        Assert.assertFalse(searchPage.getErrorMessage().isBlank(), "Error message text should not be empty");
    }

    @Test(description = "Verify invalid company name shows error")
    public void verifyInvalidSearchShowsError() {
        DemoSearchPage searchPage = new DemoSearchPage(driver);
        searchPage.search("XYZ_UNKNOWN_999");
        Assert.assertTrue(searchPage.isErrorVisible(), "Error should appear for invalid company");
    }

    @Test(description = "Verify special characters in search show error")
    public void verifySpecialCharacterSearchShowsError() {
        DemoSearchPage searchPage = new DemoSearchPage(driver);
        searchPage.search("@#$%^");
        Assert.assertTrue(searchPage.isErrorVisible(), "Error should appear for special characters");
    }
}
