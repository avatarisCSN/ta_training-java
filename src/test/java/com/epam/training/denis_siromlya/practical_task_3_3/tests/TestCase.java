package com.epam.training.denis_siromlya.practical_task_3_3.tests;

import com.epam.training.denis_siromlya.practical_task_3_3.each.Base;
import com.epam.training.denis_siromlya.practical_task_3_3.pages.HomePage;
import com.epam.training.denis_siromlya.practical_task_3_3.utils.Download;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class TestCase extends Base {
    private static final Path DOWNLOAD_DIR =
            Path.of(System.getProperty("user.dir"), "downloads");

    private static final String FILE_NAME =
            "Code_of_Ethical_Conduct.pdf";

    @Test
    void shouldDownloadCodeOfEthicalConduct() throws IOException {

        HomePage homePage = new HomePage(driver);

        homePage.open()
                .acceptCookies()
                .scrollToFooter()
                .downloadCodeOfEthicalConduct();

        System.out.println("Expected path: " +
                DOWNLOAD_DIR.resolve(FILE_NAME).toAbsolutePath());

        try (Stream<Path> files = Files.list(DOWNLOAD_DIR)) {
            files.forEach(path -> System.out.println(
                    path.getFileName() + " | size: " + path.toFile().length()
            ));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Assertions.assertTrue(
                Download.waitForDownload(DOWNLOAD_DIR, FILE_NAME),
                "PDF download was not completed"
        );

        Path downloadedFile = DOWNLOAD_DIR.resolve(FILE_NAME);

        Assertions.assertTrue(
                Files.exists(downloadedFile),
                "Downloaded PDF file does not exist"
        );

        System.out.println("======================================");
        System.out.println("PDF downloaded successfully!");
        System.out.println("File: " + downloadedFile.toAbsolutePath());
        System.out.println("Size: " + Files.size(downloadedFile) / 1024 + " KB");
        System.out.println("======================================");
    }
}


