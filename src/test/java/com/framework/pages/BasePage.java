package com.framework.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // Explicit Wait: Pauses execution until specific condition is met (max 10 seconds)
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Helper for visibility waiting
    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /*
     * Fluent Wait: Configures maximum wait time AND polling frequency.
     * WHY USED: Handles unpredictable dynamic elements by ignoring transient exceptions like NoSuchElementException.
     */
    protected WebElement fluentWaitForElement(By locator, int timeoutSec, int pollingMillis) {
        FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSec))
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return fluentWait.until(d -> d.findElement(locator));
    }

    /*
     * Custom Robust Click Strategy: Handles element interaction exceptions gracefully.
     * WHY USED: Prevents test failure when elements are overlaid or temporarily stale.
     */
    protected void click(By locator) {
        try {
            waitForVisibility(locator).click();
        } catch (ElementClickInterceptedException e) {
            clickViaJS(locator); // Fallback to JS Click if element is intercepted
        } catch (StaleElementReferenceException e) {
            waitForVisibility(locator).click(); // Retry if element re-rendered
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

    // Handles standard dropdown elements using Selenium Select class
    protected void selectByVisibleText(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    // Handles mouse interactions like Drag and Drop via Actions class
    protected void dragAndDrop(By source, By target) {
        WebElement srcElem = waitForVisibility(source);
        WebElement trgElem = waitForVisibility(target);
        Actions actions = new Actions(driver);
        actions.dragAndDrop(srcElem, trgElem).perform();
    }

    // JavaScript Click fallback
    protected void clickViaJS(By locator) {
        WebElement element = waitForVisibility(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    // Switches context to an IFrame using Explicit Wait
    protected void switchToFrame(By frameLocator) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
    }

    // Restores context back to main page DOM
    protected void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }
}