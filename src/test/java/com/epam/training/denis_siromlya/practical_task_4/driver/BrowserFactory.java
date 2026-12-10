package com.epam.training.denis_siromlya.practical_task_4.driver;


import com.epam.training.denis_siromlya.practical_task_4.utils.ConfigurationManager;
import com.epam.training.denis_siromlya.practical_task_4.utils.DownloadManager;
import com.epam.training.denis_siromlya.practical_task_4.utils.LoggerFactory;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.Locale;
import org.apache.logging.log4j.Logger;

public final class BrowserFactory {
    private static final Logger log = LoggerFactory.getLogger(BrowserFactory.class);

    private BrowserFactory() {
    }

    public static WebDriver createDriver() {
        String browser = ConfigurationManager
                .getRequired("browser")
                .toLowerCase(Locale.ROOT);

        boolean headless = ConfigurationManager.getBoolean("headless");
        log.info("Creating browser: {}", browser);

        WebDriver driver = switch (browser) {
            case "chrome" -> createChromeDriver(headless);
            case "firefox" -> createFirefoxDriver(headless);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser
                            + ". Supported browsers: chrome, firefox"
            );
        };
        log.info("Browser created successfully");

        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(ConfigurationManager.getInt("page-load-timeout")));

        if (headless) {
            driver.manage().window().setSize(new Dimension(1920, 1080));
        } else {
            driver.manage().window().maximize();
        }
        return driver;
    }

    private static WebDriver createChromeDriver(boolean headless) {
        log.info("Starting Chrome");
        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless=new");}

        options.setExperimentalOption("prefs", java.util.Map.of(
                "download.default_directory",
                DownloadManager.getDownloadDirectory().toAbsolutePath().toString(),
                "download.prompt_for_download", false,
                "plugins.always_open_pdf_externally", true,
                "safebrowsing.enabled", true
        ));
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        log.info("Starting Firefox");
        FirefoxOptions options = new FirefoxOptions();

        if (headless) {
            options.addArguments("-headless");}

        options.addPreference(
                "browser.download.folderList", 2);
        options.addPreference(
                "browser.download.dir",
                DownloadManager.getDownloadDirectory().toAbsolutePath().toString());
        options.addPreference(
                "browser.download.useDownloadDir", true);
        options.addPreference(
                "browser.helperApps.neverAsk.saveToDisk",
                "application/pdf,application/octet-stream");
        options.addPreference(
                "pdfjs.disabled", true);
        options.addPreference(
                "browser.download.manager.showWhenStarting", false);
        return new FirefoxDriver(options);
    }
}