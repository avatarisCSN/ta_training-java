package com.epam.training.denis_siromlya.practical_task_3_2.pages;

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

    @FindBy(css = "div#onetrust-button-group>button[id='onetrust-accept-btn-handler']")
    private WebElement acceptCookiesButton;

    @FindBy(css = "li.top-navigation__item.epam>" +
            "span.top-navigation__item-text>" +
            "a.top-navigation__item-link.js-op[href='/careers']")
    private WebElement careersLink;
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
    public CareersPage openCareers() {
        wait.until(ExpectedConditions.elementToBeClickable(
                careersLink
        )).click();

        return new CareersPage(driver);
    }
}