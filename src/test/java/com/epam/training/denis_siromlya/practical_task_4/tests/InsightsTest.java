
package com.epam.training.denis_siromlya.practical_task_4.tests;

import com.epam.training.denis_siromlya.practical_task_4.base.BaseTest;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.HomePage;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.insights.ArticlePage;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.insights.InsightsPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

public class InsightsTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(InsightsTest.class);

    @Test
    void shouldOpenArticleFromActiveCarouselSlide() {
        InsightsPage insightsPage = new HomePage(getDriver())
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

        assertEqualsWithLogging(
                expectedTitle,
                actualTitle,
                "Article title should match the active carousel slide title"
        );
    }
}
