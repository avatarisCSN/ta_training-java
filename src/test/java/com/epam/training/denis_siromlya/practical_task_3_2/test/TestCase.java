package com.epam.training.denis_siromlya.practical_task_3_2.test;

import com.epam.training.denis_siromlya.practical_task_3_2.each.Base;
import com.epam.training.denis_siromlya.practical_task_3_2.pages.CareersPage;
import com.epam.training.denis_siromlya.practical_task_3_2.pages.HomePage;
import com.epam.training.denis_siromlya.practical_task_3_2.pages.JobDetailsPage;
import com.epam.training.denis_siromlya.practical_task_3_2.pages.JobsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestCase extends Base {

    @Test
    void testEpam() {

        HomePage homePage = new HomePage(driver);

        CareersPage careersPage = homePage.open()
                .acceptCookies()
                .openCareers();

        JobsPage jobsPage = careersPage.openJobs();

        jobsPage.acceptCookies()
                .selectAllCountries()
                .selectRemote()
                .enterSearchKeyword("Java")
                .submitSearch();

        JobDetailsPage jobDetailsPage = jobsPage.openJobDetails()
                .apply();
        String title = jobDetailsPage.getJobTitle();

        Assertions.assertTrue(
                title.contains("Java"),
                "Expected programming language Java was not found"
        );
    }
}