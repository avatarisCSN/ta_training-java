package com.epam.training.denis_siromlya.practical_task_4.base;


import com.epam.training.denis_siromlya.practical_task_4.utils.ConfigurationManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    private static final Logger log = LogManager.getLogger(BasePage.class);

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final Actions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigurationManager.getInt("timeout"))
        );

        this.actions = new Actions(driver);
    }

    protected WebElement waitForVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected boolean waitForText(WebElement element, String text) {
        return wait.until(
                ExpectedConditions.textToBePresentInElement(element, text)
        );
    }

    protected void typeAndPressKey(WebElement element, String text, Keys key) {
        waitForClickable(element).sendKeys(text, key);
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void click(WebElement element) {
        waitForClickable(element).click();
    }

    protected void type(WebElement element, String text) {
        WebElement visibleElement = waitForVisible(element);
        visibleElement.clear();
        visibleElement.sendKeys(text);
    }
    protected List<WebElement> waitForAllVisibleLocatedBy(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
    }
    protected String getAttribute(WebElement element, String attributeName) {
        return waitForVisible(element)
                .getAttribute(attributeName);
    }

    protected String getText(WebElement element) {
        return waitForVisible(element).getText().trim();
    }
    protected void scrollTo(WebElement element) {
        actions.scrollToElement(element).perform();
    }
}