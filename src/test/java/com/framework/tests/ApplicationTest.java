package com.framework.tests;

import com.framework.listeners.RetryAnalyzer;
import com.framework.pages.HomePage;
import com.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApplicationTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void testLoginScenario() {
        getDriver().get("https://the-internet.herokuapp.com/login");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername("tomsmith")
                 .enterPassword("SuperSecretPassword!")
                 .clickLogin();

        Assert.assertTrue(loginPage.getFlashMessageText().contains("You logged into a secure area!"));
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void testJavaScriptNavigationScenario() {
        getDriver().get("https://the-internet.herokuapp.com/");

        HomePage homePage = new HomePage(getDriver());
        homePage.navigateToDeepDomViaJS();

        Assert.assertEquals(homePage.getHeaderText(), "Large & Deep DOM");
    }
}
