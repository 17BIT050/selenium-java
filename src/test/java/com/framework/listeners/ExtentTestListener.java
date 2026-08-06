package com.framework.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.framework.tests.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {
    private static final ExtentReports extent = ExtentManager.getInstance();

    // ThreadLocal ensures ExtentTest logging nodes do not overwrite each other during parallel runs
    private static final ThreadLocal<ExtentTest> testNode = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        testNode.set(test); // Attach logger to current thread
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testNode.get().log(Status.PASS, "Test Executed and Passed Successfully");
    }

    /*
     * Automatically captures Base64 Screenshot on failure and attaches it directly into HTML report
     */
    @Override
    public void onTestFailure(ITestResult result) {
        testNode.get().log(Status.FAIL, result.getThrowable()); // Log stacktrace
        try {
            String base64Screenshot = ((TakesScreenshot) BaseTest.getDriver())
                    .getScreenshotAs(OutputType.BASE64);
            testNode.get().addScreenCaptureFromBase64String(base64Screenshot, "Failure Capture");
        } catch (Exception e) {
            testNode.get().log(Status.INFO, "Failed capturing screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // Generates final HTML report file at target/ExtentReport.html
    }
}