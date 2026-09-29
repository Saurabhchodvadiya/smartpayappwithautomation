package com.saurabh.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.Scenario;

public class ScreenshotUtils {

    @SuppressWarnings("CallToPrintStackTrace")
    public static void takeScreenshot(Scenario scenario, WebDriver webDriver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) webDriver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String fileName = scenario.getName().replaceAll("[^a-zA-Z0-9.-]", "_") + "_" + timestamp + ".png";

            Files.createDirectories(Paths.get("screenshots"));
            Files.write(Paths.get("screenshots/" + fileName), screenshot);

            scenario.attach(screenshot, "image/png", scenario.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
