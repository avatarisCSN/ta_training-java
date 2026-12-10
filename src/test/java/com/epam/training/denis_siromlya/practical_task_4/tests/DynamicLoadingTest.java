package com.epam.training.denis_siromlya.practical_task_4.tests;

import com.epam.training.denis_siromlya.practical_task_4.base.BaseTest;

import com.epam.training.denis_siromlya.practical_task_4.pages.internet.LoadingPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DynamicLoadingTest extends BaseTest {

    private static final Logger log =
            LogManager.getLogger(DynamicLoadingTest.class);

    @Test
    void shouldDisplayHelloWorldAfterLoading() {
        log.info("Starting Dynamic Loading test");

        LoadingPage loadingPage = new LoadingPage(driver);

        loadingPage.open();
        log.info("Dynamic Loading page opened");

        loadingPage.clickStart();
        log.info("Start button clicked");

        loadingPage.waitForLoadingToFinish();

        String actualText = loadingPage.getResultText();

        assertEqualsWithLogging(
                "Hello World!", actualText,
                "Verify loading result");
    }

}