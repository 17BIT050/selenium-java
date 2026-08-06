package com.framework.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;

    // Synchronized thread-safe singleton initialization of Extent Report
    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("TestNG Enterprise Execution Report");
            spark.config().setDocumentTitle("Test Execution Automation Summary");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Execution Strategy", "Parallel Methods Threaded");
            extent.setSystemInfo("Java Version", "17");
        }
        return extent;
    }
}