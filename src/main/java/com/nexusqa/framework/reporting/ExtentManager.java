package com.nexusqa.framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.nexusqa.context.TestContextManager;

public final class ExtentManager {

    private static final ExtentReports extent = new ExtentReports();
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    private ExtentManager() {
        // Private constructor to prevent instantiation
    }

    public static void initReports() {
        ExtentSparkReporter spark = new ExtentSparkReporter("extent-reports/report.html");
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("NexusQA Automation Report");
        spark.config().setReportName("NexusQA Test Execution");
        extent.attachReporter(spark);
    }

    public static void flushReports() {
        extent.flush();
    }

    public static void createTest(String testName, String[] groups) {
        ExtentTest test = extent.createTest(testName);
        for (String group : groups) {
            test.assignCategory(group);
        }
        // Add execution context info
        var context = TestContextManager.getContext();
        if (context != null) {
            test.assignDevice(context.getBrowserType().toString());
        }
        extentTest.set(test);
    }

    public static void logPass(String message) {
        extentTest.get().pass(message);
    }

    public static void logFail(String message, Throwable t) {
        extentTest.get().fail(message);
        extentTest.get().fail(t);
    }

    public static void logSkip(String message) {
        extentTest.get().skip(message);
    }

    public static void addScreenshot(String path) {
        extentTest.get().addScreenCaptureFromPath(path);
    }
}
