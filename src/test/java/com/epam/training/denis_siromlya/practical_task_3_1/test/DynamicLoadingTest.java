package com.epam.training.denis_siromlya.practical_task_3_1.test;

import com.epam.training.denis_siromlya.practical_task_3_1.pages.LoadingPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


class DynamicLoadingTest extends Base {

    @Test
    void shouldDisplayHelloWorldAfterLoadingFinishes() {

        LoadingPage page = new LoadingPage(driver);

        page.open();
        page.clickStart();
        page.waitForLoadingToFinish();

        assertEquals("Hello World!", page.getResultText());
    }
}
