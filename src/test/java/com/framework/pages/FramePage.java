package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage extends BasePage {
    private final By iframeLocator = By.id("mce_0_ifr");
    private final By editorBody = By.id("tinymce");

    public FramePage(WebDriver driver) {
        super(driver);
    }

    public FramePage enterFrameAndReadText() {
        switchToFrame(iframeLocator);
        return this;
    }

    public String getEditorContent() {
        String text = getText(editorBody);
        switchToDefaultContent(); // Always restore frame focus after reading
        return text;
    }
}