package com.epam.training.denis_siromlya.practical_task_3_2.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CareersPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "div.pinned-button a.button-body[href^='https://careers.epam.com/en/jobs']")
    private WebElement jobsLink;

    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }

    public JobsPage openJobs() {
        wait.until(ExpectedConditions.elementToBeClickable(
                jobsLink
        )).click();

        return new JobsPage(driver);
    }
}