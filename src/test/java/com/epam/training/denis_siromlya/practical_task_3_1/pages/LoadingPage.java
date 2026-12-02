package com.epam.training.denis_siromlya.practical_task_3_1.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoadingPage {

    @FindBy(css = "#start button")
    private WebElement startButton;
    @FindBy(id = "loading")
    private WebElement loadingIndicator;
    @FindBy(css = "#finish h4")
    private WebElement resultText;

    private static final String PAGE_URL =
            "https://the-internet.herokuapp.com/dynamic_loading/1";
    private static final Duration TIMEOUT = Duration.ofSeconds(15);
    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoadingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);

        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(PAGE_URL);
    }

    public void clickStart() {
        wait.until(ExpectedConditions.elementToBeClickable(startButton))
                .click();
    }

    public void waitForLoadingToFinish() {
        wait.until(ExpectedConditions.visibilityOf(loadingIndicator));

        wait.until(ExpectedConditions.invisibilityOf(loadingIndicator));

        wait.until(ExpectedConditions.visibilityOf(resultText));
    }

    public String getResultText() {
        return resultText.getText();
    }
}