package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicControlsPage extends BasePage {
    private final By removeButton = By.xpath("//button[text()='Remove']");
    private final By messageLabel = By.id("message");

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public DynamicControlsPage clickRemoveAndUseFluentWait() {
        click(removeButton);
        fluentWaitForElement(messageLabel, 15, 500); // Dynamic wait for element removal response
        return this;
    }

    public String getStatusMessage() {
        return getText(messageLabel);
    }
}