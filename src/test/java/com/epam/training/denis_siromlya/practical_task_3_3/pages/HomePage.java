package com.epam.training.denis_siromlya.practical_task_3_3.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private static final String URL = "https://www.epam.com/";
    private final WebDriver driver;
    private final WebDriverWait wait;
    @FindBy(css = "#wrapper > div.footer-container.iparsys.parsys")
    private WebElement footer;

    @FindBy(css = "div.footer.section > footer > div > div > div.footer-links > div.policies > div > ul.ul.policies-right > li:nth-child(4) > a")
    private WebElement codeOfEthicalConductLink;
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
    public HomePage scrollToFooter() {
        new Actions(driver)
                .scrollToElement(footer)
                .perform();

        return this;
    }
    public HomePage downloadCodeOfEthicalConduct() {
        wait.until(ExpectedConditions.elementToBeClickable(
                codeOfEthicalConductLink
        )).click();

        return this;
    }
}
