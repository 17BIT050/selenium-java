package com.framework.tests;

import com.framework.listeners.RetryAnalyzer;
import com.framework.pages.*;
import com.framework.utils.ExcelUtils;
import org.testng.Assert; // Hard Assertion class
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class EndToEndTests extends BaseTest {

    /*
     * DataProvider: Feeds multi-row test parameters into a test script.
     * parallel = true: TestNG runs each row of test data concurrently in parallel threads!
     */
    @DataProvider(name = "loginData", parallel = true)
    public Object[][] getLoginData() {
        return ExcelUtils.getTestData("Login");
    }

    /*
     * priority = 1: Runs FIRST.
     * HARD ASSERTION EXAMPLE: Stops execution instantly if assertion fails.
     */
    @Test(priority = 1, dataProvider = "loginData", retryAnalyzer = RetryAnalyzer.class)
    public void test01_DataDrivenLogin(String username, String password, Object isSuccess) {
        getDriver().get("https://the-internet.herokuapp.com/login");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLogin();

        boolean expectedSuccess = Boolean.parseBoolean(String.valueOf(isSuccess));

        // HARD ASSERT: Execution halts instantly if the assertion returns false
        if (expectedSuccess) {
            Assert.assertTrue(loginPage.getFlashMessageText().contains("You logged into a secure area!"),
                    "HARD ASSERT FAILED: Success banner not displayed.");
        } else {
            Assert.assertTrue(loginPage.getFlashMessageText().contains("Your username is invalid!"),
                    "HARD ASSERT FAILED: Validation banner not displayed.");
        }
    }

    /*
     * priority = 2: Runs SECOND.
     * SOFT ASSERTION EXAMPLE: Multiple checks run without stopping execution on failure.
     */
    @Test(priority = 2, retryAnalyzer = RetryAnalyzer.class)
    public void test02_DropdownSelectionWithSoftAssert() {
        getDriver().get("https://the-internet.herokuapp.com/dropdown");

        DropdownPage dropdownPage = new DropdownPage(getDriver());
        dropdownPage.selectOption("Option 2");

        /*
         * SOFT ASSERTS: If Soft Assert 1 fails, execution STILL CONTINUES to Soft Assert 2!
         */
        getSoftAssert().assertTrue(getDriver().getTitle().contains("The Internet"),
                "SOFT ASSERT 1 FAILED: Page title mismatch.");

        getSoftAssert().assertTrue(dropdownPage.getSelectedValue().contains("Option 2"),
                "SOFT ASSERT 2 FAILED: Dropdown value mismatch.");

        /*
         * CRITICAL MANDATORY CALL: assertAll() consolidates all soft assertions.
         * If any soft assertion failed, assertAll() marks the test method as FAILED here.
         */
        getSoftAssert().assertAll();
    }

    // priority = 3: Drag & Drop execution
    @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class)
    public void test03_DragAndDropAction() {
        getDriver().get("https://the-internet.herokuapp.com/drag_and_drop");

        DragAndDropPage dragPage = new DragAndDropPage(getDriver());
        dragPage.performDragAndDrop();

        Assert.assertNotNull(dragPage.getColumnAHeaderText(), "HARD ASSERT FAILED: Column header is null.");
    }

    // priority = 4: Iframe Interaction
    @Test(priority = 4, retryAnalyzer = RetryAnalyzer.class)
    public void test04_IframeInteraction() {
        getDriver().get("https://the-internet.herokuapp.com/tinymce");

        FramePage framePage = new FramePage(getDriver());
        framePage.enterFrameAndReadText();

        Assert.assertNotNull(framePage.getEditorContent(), "HARD ASSERT FAILED: Iframe body empty.");
    }

    /*
     * priority = 5: TestNG Parameterization using xml parameters
     */
    @Test(priority = 5, retryAnalyzer = RetryAnalyzer.class)
    @Parameters({"baseUrl"})
    public void test05_FluentWaitDynamicControls(@Optional("https://the-internet.herokuapp.com") String baseUrl) {
        getDriver().get(baseUrl + "/dynamic_controls");

        DynamicControlsPage dynamicPage = new DynamicControlsPage(getDriver());
        dynamicPage.clickRemoveAndUseFluentWait();

        Assert.assertEquals(dynamicPage.getStatusMessage(), "It's gone!", "HARD ASSERT FAILED: Status mismatch.");
    }
}