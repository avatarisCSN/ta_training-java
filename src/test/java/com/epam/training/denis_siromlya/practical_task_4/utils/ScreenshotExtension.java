package com.epam.training.denis_siromlya.practical_task_4.utils;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.epam.training.denis_siromlya.practical_task_4.base.WebDriverProvider;
import java.io.ByteArrayInputStream;
public class ScreenshotExtension implements TestExecutionExceptionHandler {

    private static final Logger log =
            LogManager.getLogger(ScreenshotExtension.class);

    @Override
    public void handleTestExecutionException(
            ExtensionContext context,
            Throwable throwable) throws Throwable {

        try {
            Object testInstance = context.getRequiredTestInstance();

            WebDriver driver = ((WebDriverProvider) testInstance).getDriver();

            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                Allure.addAttachment(
                        "Screenshot on failure",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png");

                log.error(
                        "Test failed: {}. Screenshot attached to Allure report",
                        context.getDisplayName());
            }

        } catch (Exception e) {
            log.error("Failed to capture screenshot", e);
        }
        throw throwable;
    }
}