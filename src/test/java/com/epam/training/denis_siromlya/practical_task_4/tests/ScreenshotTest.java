package com.epam.training.denis_siromlya.practical_task_4.tests;

import com.epam.training.denis_siromlya.practical_task_4.base.BaseTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

class ScreenshotTest extends BaseTest {

    @Test
    void shouldCaptureScreenshotOnFailure() {
        driver.get("https://www.epam.com/");

        fail("Intentional failure to test screenshot");
    }
}