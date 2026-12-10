package com.epam.training.denis_siromlya.practical_task_4.pages.internet;

import com.epam.training.denis_siromlya.practical_task_4.base.BasePage;
import com.epam.training.denis_siromlya.practical_task_4.utils.ConfigurationManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoadingPage extends BasePage {

    private static final String URL =
            ConfigurationManager.getRequired("loading.url");

    @FindBy(css = "#start button")
    private WebElement startButton;

    @FindBy(id = "loading")
    private WebElement loadingIndicator;

    @FindBy(css = "#finish h4")
    private WebElement resultText;

    public LoadingPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public LoadingPage open() {
        log.info("Navigating to: {}", URL);
        driver.get(URL);
        log.info("Successfully navigated to: {}", driver.getCurrentUrl());
        return this;
    }

    public LoadingPage clickStart() {
        click(startButton);
        return this;
    }

    public LoadingPage waitForLoadingToFinish() {
        wait.until(ExpectedConditions.visibilityOf(loadingIndicator));
        wait.until(ExpectedConditions.invisibilityOf(loadingIndicator));
        waitForVisible(resultText);

        return this;
    }

    public String getResultText() {
        return getText(resultText);
    }
}
