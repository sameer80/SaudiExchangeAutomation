package com.saudiexchange.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.saudiexchange.config.ConfigReader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ExtentReportManager {

    private static ExtentReports extentReports;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getInstance() {
        if (extentReports == null) {
            extentReports = createReport();
        }
        return extentReports;
    }

    private static ExtentReports createReport() {
        Path reportDir = resolveReportDirectory();
        try {
            Files.createDirectories(reportDir);
        } catch (Exception ignored) {
            // Directory may already exist.
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path reportPath = reportDir.resolve("ExtentReport_" + timestamp + ".html");

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath.toString());
        sparkReporter.config().setDocumentTitle("Saudi Exchange Automation Report");
        sparkReporter.config().setReportName("Execution Summary");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setTimeStampFormat("dd MMM yyyy HH:mm:ss");

        ExtentReports reports = new ExtentReports();
        reports.attachReporter(sparkReporter);
        reports.setSystemInfo("Application", "Saudi Exchange Website");
        reports.setSystemInfo("Environment", ConfigReader.get("base.url"));
        reports.setSystemInfo("Browser", ConfigReader.get("browser", "chrome"));
        reports.setSystemInfo("Framework", "Selenium + TestNG + Maven");
        return reports;
    }

    private static Path resolveReportDirectory() {
        String configuredPath = ConfigReader.get("report.path", "../Reports");
        Path fromWorkingDir = Paths.get(System.getProperty("user.dir")).resolve(configuredPath).normalize();
        if (Files.exists(fromWorkingDir.getParent())) {
            return fromWorkingDir;
        }
        return Paths.get(System.getProperty("projectRoot", "."))
                .resolve("Automation_Framework")
                .resolve("Reports");
    }
}
