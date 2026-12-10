package com.epam.training.denis_siromlya.practical_task_4.pages.epam.careers;

import com.epam.training.denis_siromlya.practical_task_4.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class JobsPage extends BasePage {

    @FindBy(css = "div#onetrust-button-group>button[id='onetrust-accept-btn-handler']")
    private WebElement acceptCookiesButton;

    @FindBy(css = "[data-testid='dropdown-value']")
    private WebElement selectedCountry;

    @FindBy(css = "input[aria-label='Choose your country']")
    private WebElement countryInput;

    @FindBy(css = "input[name='vacancy_type-Remote'] + label")
    private WebElement remoteLabel;

    @FindBy(css = "input[name='search'][placeholder='Search by Role or Keyword'][data-testid='search-input']")
    private WebElement searchInput;

    @FindBy(css = "button[name='submit_search_box_button'][type='submit']")
    private WebElement submitButton;

    private static final By JOB_CARDS =
            By.cssSelector("div.JobCard_panel__gTD7e");

    private static final By JOB_LINK =
            By.cssSelector("a[data-testid='job-card-link']");
    private static final String jobAttributeName = "data-event-result";

    public JobsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public JobsPage acceptCookies() {
        click(acceptCookiesButton);
        return this;
    }

    public JobsPage selectAllCountries() {
        waitForVisible(selectedCountry);

        if (!getText(selectedCountry).equals("All available countries")) {
            typeAndPressKey(countryInput, "All", Keys.ENTER);
            waitForText(selectedCountry, "All available countries");
        }
        return this;
    }

    public JobsPage selectRemote() {
        click(remoteLabel);
        return this;
    }

    public JobsPage enterSearchKeyword(String keyword) {
        type(searchInput, keyword);
        return this;
    }

    public JobsPage submitSearch() {
        click(submitButton);
        return this;
    }

    public JobDetailsPage openJobDetails() {
        List<WebElement> jobLinks = waitForAllVisibleLocatedBy(JOB_LINK);

        WebElement jobLink = jobLinks.get(jobLinks.size() - 1);

        String jobName = jobLink.getAttribute(jobAttributeName);
        click(jobLink);

        return new JobDetailsPage(driver, jobName);
    }
}