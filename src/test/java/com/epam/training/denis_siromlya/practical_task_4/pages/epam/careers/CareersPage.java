package com.epam.training.denis_siromlya.practical_task_4.pages.epam.careers;


import com.epam.training.denis_siromlya.practical_task_4.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CareersPage extends BasePage {

    @FindBy(css = "div.pinned-button a.button-body[href^='https://careers.epam.com/en/jobs']")
    private WebElement jobsButton;

    public CareersPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public JobsPage openJobs() {
        click(jobsButton);
        return new JobsPage(driver);
    }
}