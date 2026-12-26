package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Day 2 | Topic: Screenshots | Sub-topic: TakesScreenshot Utility
 * Slide: #34
 * Target URL: https://demoqa.com/
 *
 * Reusable utility that captures the current browser viewport to
 * {@code target/screenshots/<name>.png} using standard Java NIO APIs
 * (no Apache Commons IO dependency required).
 */
public final class ScreenshotHelper {

    private ScreenshotHelper() {
        // Utility class — prevent instantiation
    }

    /**
     * Captures a PNG screenshot of the active WebDriver window.
     *
     * @param driver active WebDriver instance
     * @param name   base file name (without {@code .png} extension)
     * @return path to the saved screenshot file
     * @throws IOException if creating the directory or copying the file fails
     */
    public static Path capture(WebDriver driver, String name) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path dest = Path.of("target/screenshots/" + name + ".png");
        Files.createDirectories(dest.getParent());
        return Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
    }
}
