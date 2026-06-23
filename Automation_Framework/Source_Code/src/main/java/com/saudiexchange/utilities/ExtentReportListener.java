package com.saudiexchange.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.saudiexchange.config.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        extentReports = ExtentReportManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extentReports.createTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        test.assignCategory(result.getTestClass().getName());
        TEST.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().log(Status.PASS, "Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = TEST.get();
        test.log(Status.FAIL, result.getThrowable());
        if (ConfigReader.getBoolean("screenshot.on.failure", true)) {
            String screenshotPath = captureScreenshot(result.getMethod().getMethodName());
            if (screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath);
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().log(Status.SKIP, result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    public static void logInfo(String message) {
        ExtentTest test = TEST.get();
        if (test != null) {
            test.log(Status.INFO, message);
        }
    }

    public static void logPassStep(String message) {
        ExtentTest test = TEST.get();
        if (test != null) {
            test.log(Status.PASS, message);
        }
    }

    private String captureScreenshot(String testName) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (!(driver instanceof TakesScreenshot screenshotDriver)) {
                return null;
            }
            byte[] bytes = screenshotDriver.getScreenshotAs(OutputType.BYTES);
            Path screenshotDir = resolveScreenshotDirectory();
            Files.createDirectories(screenshotDir);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path filePath = screenshotDir.resolve(testName + "_" + timestamp + ".png");
            Files.write(filePath, bytes);
            return filePath.toString();
        } catch (Exception exception) {
            return null;
        }
    }

    private Path resolveScreenshotDirectory() {
        String configuredPath = ConfigReader.get("screenshot.path", "../../Screenshots");
        return Paths.get(System.getProperty("user.dir")).resolve(configuredPath).normalize();
    }
}
