package com.saudiexchange.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    public static String capture(WebDriver driver, String name) {
        try {
            if (!(driver instanceof TakesScreenshot screenshotDriver)) {
                return null;
            }
            byte[] bytes = screenshotDriver.getScreenshotAs(OutputType.BYTES);
            Path screenshotDir = Paths.get(System.getProperty("user.dir"))
                    .resolve("../../Screenshots")
                    .normalize();
            Files.createDirectories(screenshotDir);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path filePath = screenshotDir.resolve(name + "_" + timestamp + ".png");
            Files.write(filePath, bytes);
            return filePath.toString();
        } catch (Exception exception) {
            return null;
        }
    }
}
