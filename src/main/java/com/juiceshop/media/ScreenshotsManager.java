
package com.juiceshop.media;

import com.juiceshop.utils.TimeManager;
import com.juiceshop.utils.logs.LogsManager;
import com.juiceshop.utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotsManager {

    public static final String SCREEMSHOTS_PATH =
            Path.of(System.getProperty("user.dir"),
                    "test-output",
                    "screenshots").toString();

    private static Path getScreenshotsDirectory() throws Exception {
        Path directory = Path.of(SCREEMSHOTS_PATH);
        Files.createDirectories(directory);
        return directory;
    }

    private static String sanitizeFileName(String fileName) {
        return fileName.replaceAll("[\\\\/:*?\"<>|]", "_")
                .replaceAll("\\s+", "_");
    }

    // Take full page screenshot
    public static void takeFullPageScreenshot(
            WebDriver driver, String screenshotName) {

        try {
            Path screenshotsDirectory = getScreenshotsDirectory();

            File screenshotFile =
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String fileName = sanitizeFileName(screenshotName)
                    + "-" + TimeManager.getTimeStamp() + ".png";

            Path screenshotDestination =
                    screenshotsDirectory.resolve(fileName);

            FileUtils.copyFile(screenshotFile, screenshotDestination.toFile());

            AllureAttachmentManager.attachScreenshot(
                    screenshotName,
                    screenshotDestination.toAbsolutePath().toString()
            );

            LogsManager.info("Screenshot saved successfully: "
                    + screenshotDestination.toAbsolutePath());

        } catch (Exception e) {
            LogsManager.error("Capturing Screenshot Failed: " + e.getMessage());
        }
    }

    // Take screenshot of a specific element
    public static void takeElementScreenshot(
            WebDriver driver, By elementSelector) {

        try {
            Path screenshotsDirectory = getScreenshotsDirectory();

            var element = driver.findElement(elementSelector);

            String ariaName = element.getAccessibleName();

            if (ariaName == null || ariaName.isBlank()) {
                ariaName = "element";
            }

            File screenshotFile =
                    element.getScreenshotAs(OutputType.FILE);

            String fileName = sanitizeFileName(ariaName)
                    + "-" + TimeManager.getTimeStamp() + ".png";

            Path screenshotDestination =
                    screenshotsDirectory.resolve(fileName);

            FileUtils.copyFile(screenshotFile, screenshotDestination.toFile());

            LogsManager.info("Element screenshot saved successfully: "
                    + screenshotDestination.toAbsolutePath());

        } catch (Exception e) {
            LogsManager.error(
                    "Failed to capture element screenshot: " + e.getMessage()
            );
        }
    }
}
