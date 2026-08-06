package com.framework.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Standard Selenium Interaction Utilities ---

    protected WebElement waitForVisibility(By locator) {
        // Automatically throws native org.openqa.selenium.TimeoutException if not found
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        try {
            waitForVisibility(locator).click();
        } catch (ElementClickInterceptedException e) {
            // Fallback to JavascriptExecutor if blocked/intercepted
            clickViaJS(locator);
        } catch (StaleElementReferenceException e) {
            // Simple retry strategy for DOM re-renders
            waitForVisibility(locator).click();
        }
    }

    protected void sendKeys(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    // --- Actions Class ---
    protected void hoverAndClick(By hoverLocator, By clickLocator) {
        WebElement hoverTarget = waitForVisibility(hoverLocator);
        WebElement clickTarget = waitForVisibility(clickLocator);

        Actions actions = new Actions(driver);
        actions.moveToElement(hoverTarget)
               .pause(Duration.ofMillis(300))
               .click(clickTarget)
               .build()
               .perform();
    }

    // --- JavascriptExecutor ---
    protected void clickViaJS(By locator) {
        WebElement element = waitForVisibility(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    protected void scrollToElement(By locator) {
        WebElement element = waitForVisibility(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // --- Alerts, Frames & Windows ---
    protected String acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    protected void switchToFrame(String frameId) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameId));
    }

    protected void switchToWindowByTitle(String title) {
        String current = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
            if (driver.getTitle().contains(title)) return;
        }
        driver.switchTo().window(current);
    }
}
