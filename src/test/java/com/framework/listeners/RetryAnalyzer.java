package com.framework.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/*
 * RetryAnalyzer: Retries failed tests automatically.
 * WHY USED: Eliminates false negatives caused by network glitches or flaky environments.
 */
public class RetryAnalyzer implements IRetryAnalyzer {
    private int count = 0;
    private static final int maxRetry = 1; // Retry failed tests up to 1 time

    @Override
    public boolean retry(ITestResult result) {
        if (count < maxRetry) {
            count++;
            return true; // Re-executes test method
        }
        return false;
    }
}