package com.epam.training.denis_siromlya.practical_task_3_4.tests;

import com.epam.training.denis_siromlya.practical_task_3_4.each.Base;
import com.epam.training.denis_siromlya.practical_task_3_4.pages.ArticlePage;
import com.epam.training.denis_siromlya.practical_task_3_4.pages.HomePage;
import com.epam.training.denis_siromlya.practical_task_3_4.pages.InsightsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class TestCase extends Base {
    @Test
    void test() {
        InsightsPage insightsPage = new HomePage(driver)
                .open()
                .acceptCookies()
                .openInsights();

        String firstTitle = insightsPage.getActiveSlideTitle();
        insightsPage.swipe();

        String secondTitle = insightsPage.getActiveSlideTitle();
        insightsPage.swipe();

        String thirdTitle = insightsPage.getActiveSlideTitle();
        insightsPage.swipe();

        String expectedTitle = insightsPage.getActiveSlideTitle();
        ArticlePage articlePage = insightsPage.openActiveArticle();
        String actualTitle = articlePage.getArticleTitle();

        Assertions.assertEquals(expectedTitle, actualTitle);

    }

}
