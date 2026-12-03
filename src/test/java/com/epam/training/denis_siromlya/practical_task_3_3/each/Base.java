package com.epam.training.denis_siromlya.practical_task_3_3.each;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Base {

    protected WebDriver driver;

    @BeforeEach
    protected void setUp() {
        Path downloadDir = Path.of(
                System.getProperty("user.dir"), "downloads"
        );

        try {
            Files.createDirectories(downloadDir);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir.toAbsolutePath().toString());
//        prefs.put("download.prompt_for_download", false);
//        prefs.put("plugins.always_open_pdf_externally", true);

        options.setExperimentalOption("prefs", prefs);
        driver = new ChromeDriver(options);
    }

//    @AfterEach
//    protected void setDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
}