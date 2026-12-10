package com.epam.training.denis_siromlya.practical_task_4.base;

import com.epam.training.denis_siromlya.practical_task_4.driver.BrowserFactory;
import com.epam.training.denis_siromlya.practical_task_4.utils.ScreenshotExtension;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.TestInfo;

@ExtendWith(ScreenshotExtension.class)
public abstract class BaseTest implements WebDriverProvider {
    private static final Logger log = LogManager.getLogger(BaseTest.class);

    protected WebDriver driver;

    @BeforeEach
    protected void setUp(TestInfo testInfo) {
        log.info("========== TEST STARTED: {} ==========",
                testInfo.getDisplayName());
        driver = BrowserFactory.createDriver();
        log.info("Browser initialized successfully");
    }

    @AfterEach
    protected void setDown(TestInfo testInfo) {
        log.info("========== TEST FINISHED: {} ==========",
                testInfo.getDisplayName());
        if (driver != null) {
            try {
                driver.quit();
                log.info("Browser closed successfully");
            } finally {
                driver = null;
            }
        }
    }
    @Override
    public WebDriver getDriver() {
        return driver;
    }
    protected void assertEqualsWithLogging(
            String expected, String actual,
            String message) {
        try {
            Assertions.assertEquals(expected, actual, message);
            log.info("Assertion passed: {}", message);
        } catch (AssertionError error) {
            log.error("Assertion failed: {}", message, error);
            throw error;
        }
    }
}