package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By deepDomLink = By.linkText("Large & Deep DOM");
    private final By pageHeader = By.tagName("h3");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage navigateToDeepDomViaJS() {
        scrollToElement(deepDomLink);
        clickViaJS(deepDomLink);
        return this;
    }

    public String getHeaderText() {
        return getText(pageHeader);
    }
}
