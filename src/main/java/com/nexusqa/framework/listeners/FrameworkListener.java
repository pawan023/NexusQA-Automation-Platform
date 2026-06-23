package com.nexusqa.framework.listeners;

import com.nexusqa.context.ExecutionContext;
import com.nexusqa.context.ExecutionContextHolder;
import com.nexusqa.context.TestContextManager;
import com.nexusqa.framework.reporting.ExtentManager;
import com.nexusqa.utils.ScreenshotUtils;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class FrameworkListener implements ITestListener, ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        // Create and hold the single ExecutionContext for the suite
        ExecutionContext context = new ExecutionContext(); // Simplified for V1
        ExecutionContextHolder.setContext(context);
        ExtentManager.initReports();
    }

    @Override
    public void onFinish(ISuite suite) {
        ExtentManager.flushReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String[] groups = result.getMethod().getGroups();
        ExtentManager.createTest(testName, groups);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.logPass(result.getName() + " passed.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.logFail(result.getName() + " failed.", result.getThrowable());
        // Trigger screenshot capture
        String screenshotPath = ScreenshotUtils.captureScreenshot(result.getName());
        ExtentManager.addScreenshot(screenshotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.logSkip(result.getName() + " skipped.");
    }
}
