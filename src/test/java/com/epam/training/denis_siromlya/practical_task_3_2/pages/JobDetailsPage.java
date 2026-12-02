package com.epam.training.denis_siromlya.practical_task_3_2.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JobDetailsPage {

    @FindBy(css = "[data-testid='job-description']")
    private WebElement description;
    @FindBy(css = "h1[data-testid='job-details-banner-title']")
    private WebElement jobTitle;
    @FindBy(id = "modal-title")
    private WebElement applicationModalTitle;
    private final WebDriver driver;
    private final WebDriverWait wait;
    private String name;
    public JobDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }
    public JobDetailsPage(WebDriver driver, String name) {
        this(driver);
        this.name = name;
    }

    public JobDetailsPage apply() {
        String applySelector = "button[data-testid='buttonComponent']"
                + "[data-event-result^='" + name + "']";
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(applySelector)))
                .click();
        wait.until(ExpectedConditions.visibilityOf(applicationModalTitle));
        return this;
    }

    public String getDescription() {
        wait.until(ExpectedConditions.visibilityOf(description));
        return description.getText();
    }

    public String getJobTitle() {
        return wait.until(
                ExpectedConditions.visibilityOf(jobTitle)
        ).getText();
    }

    public String getApplicationModalTitle() {
        return wait.until(
                ExpectedConditions.visibilityOf(applicationModalTitle)
        ).getText();
    }
}
