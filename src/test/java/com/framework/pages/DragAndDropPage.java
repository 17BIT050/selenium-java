package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DragAndDropPage extends BasePage {
    private final By columnA = By.id("column-a");
    private final By columnB = By.id("column-b");

    public DragAndDropPage(WebDriver driver) {
        super(driver);
    }

    public DragAndDropPage performDragAndDrop() {
        dragAndDrop(columnA, columnB);
        return this;
    }

    public String getColumnAHeaderText() {
        return getText(columnA);
    }
}