package com.epam.training.denis_siromlya.practical_task_4.tests;

import com.epam.training.denis_siromlya.practical_task_4.base.BaseTest;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.HomePage;
import com.epam.training.denis_siromlya.practical_task_4.utils.DownloadManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class DownloadTest extends BaseTest {
    private static final Logger log =
            LogManager.getLogger(DownloadTest.class);

    private static final String FILE_NAME =
            "Code_of_Ethical_Conduct.pdf";

    @Test
    void shouldDownloadCodeOfEthicalConduct() throws IOException {

        Path downloadDirectory =
                DownloadManager.getDownloadDirectory();

        Path downloadedFile =
                downloadDirectory.resolve(FILE_NAME);

        Files.deleteIfExists(downloadedFile);

        log.info("Starting PDF download test");

        HomePage homePage = new HomePage(getDriver());

        homePage.open();
        homePage.acceptCookies();
        homePage.scrollToFooter();
        homePage.downloadCodeOfEthicalConduct();

        Path actualFile =
                DownloadManager.waitForDownload(FILE_NAME);

        log.info("Downloaded file: {}", actualFile.toAbsolutePath());
        log.info("Downloaded file size: {} bytes",
                Files.size(actualFile));

        Allure.step("Verify downloaded PDF");
        assertAll(
                () -> assertTrue(
                        Files.exists(actualFile),
                        "Downloaded PDF file does not exist"),
                () -> assertTrue(
                        Files.size(actualFile) > 0,
                        "Downloaded PDF file is empty"),
                () -> assertEquals(
                        FILE_NAME,
                        actualFile.getFileName().toString(),
                        "Downloaded file name does not match"));
        log.info("PDF download test completed successfully");
    }
}
