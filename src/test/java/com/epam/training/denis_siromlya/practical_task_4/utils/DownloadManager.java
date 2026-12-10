package com.epam.training.denis_siromlya.practical_task_4.utils;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.FluentWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public final class DownloadManager {

    private DownloadManager() {
    }

    public static Path getDownloadDirectory() {
        Path directory = Path.of(
                System.getProperty("user.dir"),
                ConfigurationManager.getRequired("download-dir")
        );

        try {
            Files.createDirectories(directory);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Cannot create download directory: " + directory, e
            );
        }

        return directory;
    }

    public static Path waitForDownload(String fileName) {
        Path directory = getDownloadDirectory();
        Path downloadedFile = directory.resolve(fileName);

        try {
            return new FluentWait<>(directory)
                    .withTimeout(Duration.ofSeconds(
                            ConfigurationManager.getInt("download-timeout")
                    ))
                    .pollingEvery(Duration.ofMillis(500))
                    .until(path -> {
                        if (!Files.exists(downloadedFile)) {
                            return null;
                        }

                        try {
                            long size = Files.size(downloadedFile);

                            boolean hasTemporaryFiles;

                            try (var files = Files.list(directory)) {
                                hasTemporaryFiles = files.anyMatch(file -> {
                                    String name = file.getFileName().toString();

                                    return name.endsWith(".crdownload")
                                            || name.endsWith(".part")
                                            || name.endsWith(".tmp");
                                });
                            }

                            return size > 0 && !hasTemporaryFiles
                                    ? downloadedFile
                                    : null;

                        } catch (IOException e) {
                            return null;
                        }
                    });

        } catch (TimeoutException e) {
            throw new AssertionError(
                    "File was not downloaded within the timeout: " + fileName,
                    e
            );
        }
    }
}