package com.epam.training.denis_siromlya.practical_task_4.tests;




import com.epam.training.denis_siromlya.practical_task_4.base.BaseTest;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.HomePage;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.careers.CareersPage;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.careers.JobDetailsPage;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.careers.JobsPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class EpamCareersTest extends BaseTest {

    @Test
    void shouldFindAndOpenJavaRemoteVacancy() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookies();

        CareersPage careersPage = homePage.openCareers();

        JobsPage jobsPage = careersPage.openJobs();
        jobsPage.acceptCookies();
        jobsPage.selectAllCountries();
        jobsPage.selectRemote();
        jobsPage.enterSearchKeyword("Java");
        jobsPage.submitSearch();

        JobDetailsPage jobDetailsPage = jobsPage.openJobDetails();

        String jobTitle = jobDetailsPage.getJobTitle();

        assertTrue(
                jobTitle.toLowerCase().contains("java"),
                "Opened vacancy title should contain Java, actual: " + jobTitle
        );
    }
}
