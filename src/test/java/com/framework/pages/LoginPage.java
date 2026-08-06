package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    // Locators encapsulated privately to uphold Object-Oriented Encapsulation
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By flashMessage = By.cssSelector("#flash");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Method chaining implementation (returns 'this' instance)
    public LoginPage enterUsername(String username) {
        sendKeys(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        sendKeys(passwordInput, password);
        return this;
    }

    public LoginPage clickLogin() {
        click(loginButton);
        return this;
    }

    public String getFlashMessageText() {
        return getText(flashMessage);
    }
}