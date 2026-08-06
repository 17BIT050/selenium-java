package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DropdownPage extends BasePage {
    private final By dropdownLocator = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public DropdownPage selectOption(String optionText) {
        selectByVisibleText(dropdownLocator, optionText);
        return this;
    }

    public String getSelectedValue() {
        return getText(dropdownLocator);
    }
}