package com.epam.training.denis_siromlya.practical_task_3_2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class JobsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "div#onetrust-button-group>button[id='onetrust-accept-btn-handler']")
    private WebElement acceptCookiesButton;
    @FindBy(css = "[data-testid='dropdown-value']")
    private WebElement selectedCountry;
    @FindBy(css = "input[aria-label='Choose your country']")
    private WebElement countryInput;
    @FindBy(css = "input[type='checkbox'][name='vacancy_type-Remote']")
    private WebElement remoteCheckbox;
    @FindBy(css = "input[name='vacancy_type-Remote'] + label")
    private WebElement remoteLabel;
    @FindBy(css = "input[name='search'][placeholder='Search by Role or Keyword'][data-testid='search-input']")
    private WebElement searchInput;
    @FindBy(css = "button[name='submit_search_box_button'][type='submit']")
    private WebElement submitSearchButton;
    @FindBy(css = "div.JobCard_panel__gTD7e")
    private List<WebElement> jobCards;
    private static final By JOB_LINK =
            By.cssSelector("a[data-testid='job-card-link']");
    private static final String jobAttributeName = "data-event-result";

    public JobsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }

    public JobsPage acceptCookies() {
        wait.until(ExpectedConditions.elementToBeClickable(
                acceptCookiesButton
        )).click();

        return this;
    }

    public JobsPage selectAllCountries() {
        wait.until(ExpectedConditions.visibilityOf(selectedCountry));

        if (!selectedCountry.getText().equals("All available countries")) {
            wait.until(ExpectedConditions.elementToBeClickable(
                    countryInput
            )).sendKeys("All", Keys.ENTER);

            wait.until(ExpectedConditions.textToBePresentInElement(
                    selectedCountry,
                    "All available countries"
            ));
        }

        return this;
    }

    public JobsPage selectRemote() {
        // wait.until(ExpectedConditions.visibilityOf(remoteCheckbox));
        wait.until(ExpectedConditions.elementToBeClickable(remoteLabel));

        if (!remoteCheckbox.isSelected()) {
            remoteLabel.click();
        }

        return this;
    }

    public JobsPage enterSearchKeyword(String keyword) {
        wait.until(ExpectedConditions.elementToBeClickable(
                searchInput
        ));

        searchInput.clear();
        searchInput.sendKeys(keyword);

        return this;
    }

    public JobsPage submitSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(
                submitSearchButton
        )).click();

        return this;
    }

    public JobDetailsPage openJobDetails() {
        wait.until(ExpectedConditions.visibilityOfAllElements(jobCards));

        WebElement lastJob = jobCards.get(jobCards.size() - 1);
        WebElement jobLink = lastJob.findElement(JOB_LINK);
        String jobName = jobLink.getAttribute(jobAttributeName);
        wait.until(ExpectedConditions.elementToBeClickable(jobLink)).click();

        return new JobDetailsPage(driver, jobName);
    }
}