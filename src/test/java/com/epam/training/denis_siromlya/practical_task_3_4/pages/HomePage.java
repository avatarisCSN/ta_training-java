package com.epam.training.denis_siromlya.practical_task_3_4.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private static final String URL = "https://www.epam.com/";
    private final WebDriver driver;
    private final WebDriverWait wait;
    @FindBy(css = "ul.top-navigation__row > li:nth-child(3).top-navigation__item > span.top-navigation__item-text > a")
    private WebElement insightsButton;
    @FindBy(css = "div#onetrust-button-group>button[id='onetrust-accept-btn-handler']")
    private WebElement acceptCookiesButton;
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }
    public HomePage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOf(acceptCookiesButton));
        return this;
    }
    public HomePage acceptCookies() {
        wait.until(ExpectedConditions.elementToBeClickable(
                acceptCookiesButton
        )).click();

        return this;
    }
    public InsightsPage openInsights() {
        wait.until(ExpectedConditions.elementToBeClickable(insightsButton))
        .click();
        return new InsightsPage(driver);
    }
}
