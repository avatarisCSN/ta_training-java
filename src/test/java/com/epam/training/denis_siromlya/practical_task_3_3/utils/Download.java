package com.epam.training.denis_siromlya.practical_task_3_3.utils;

import org.openqa.selenium.support.ui.FluentWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.stream.Stream;

public class Download {

    public static boolean waitForDownload(Path directory, String fileName) {
        Path file = directory.resolve(fileName);

        return new FluentWait<>(directory)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(500))
                .until(dir -> {
                    try (Stream<Path> files = Files.list(dir)) {

                        boolean downloading = files.anyMatch(path ->
                                path.toString().endsWith(".crdownload")
                                        || path.toString().endsWith(".tmp")
                        );

                        return Files.exists(file)
                                && Files.size(file) > 0
                                && !downloading;

                    } catch (IOException e) {
                        return false;
                    }
                });
    }
}