package com.epam.training.denis_siromlya.practical_task_4.pages.epam.careers;

import com.epam.training.denis_siromlya.practical_task_4.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JobDetailsPage extends BasePage {

    @FindBy(css = "[data-testid='job-description']")
    private WebElement description;

    @FindBy(css = "h1[data-testid='job-details-banner-title']")
    private WebElement jobTitle;

    @FindBy(id = "modal-title")
    private WebElement applicationModalTitle;

    private final String jobName;

    public JobDetailsPage(WebDriver driver, String jobName) {
        super(driver);
        this.jobName = jobName;
        PageFactory.initElements(driver, this);
    }

    public JobDetailsPage apply() {
        By applyButton = By.cssSelector(
                "button[data-testid='buttonComponent'][data-event-result='"
                        + jobName + "']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(applyButton)).click();

        return this;
    }

    public String getDescription() {
        return getText(description);
    }

    public String getJobTitle() {
        return getText(jobTitle);
    }

    public String getApplicationModalTitle() {
        return getText(applicationModalTitle);
    }
}