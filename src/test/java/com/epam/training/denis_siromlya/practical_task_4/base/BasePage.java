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
    protected static final Logger log = LogManager.getLogger(BasePage.class);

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

    protected void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        driver.get(url);
        log.info("Successfully navigated to: {}", driver.getCurrentUrl());
    }

    protected WebElement waitForVisible(WebElement element) {
        log.info("Waiting for element to become visible");
        WebElement visibleElement =
                wait.until(ExpectedConditions.visibilityOf(element));
        log.info("Element is visible");
        return visibleElement;
    }
    protected boolean waitForText(WebElement element, String text) {
        log.info("Waiting for text '{}' to appear in element", text);
        boolean result =  wait.until(ExpectedConditions.textToBePresentInElement(element, text));
        log.info("Text '{}' appeared in element", text);
        return result;
    }

    protected WebElement waitForClickable(WebElement element) {
        log.info("Waiting for element to become clickable");
        WebElement clickableElement  =  wait.until(ExpectedConditions.elementToBeClickable(element));
        log.info("Element became clickable");
        return clickableElement;
    }

    protected List<WebElement> waitForAllVisibleLocatedBy(By locator) {
        log.info("Waiting for all elements to become visible. Locator: {}", locator);
        List<WebElement> elements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        log.info("Found {} visible elements using locator: {}", elements.size(), locator);
        return elements;
    }

    protected void typeAndPressKey(WebElement element, String text, Keys key) {
        Allure.step("Type text and press key", () -> {
            waitForClickable(element).sendKeys(text, key);
            log.info("Typed text and pressed key");
        });
    }

    protected void click(WebElement element) {
        Allure.step("Click element", () -> {
            waitForClickable(element).click();
            log.info("Clicked element: {}", element);
        });
    }
    protected void type(WebElement element, String text) {
        Allure.step("Enter text into element", () -> {
            WebElement visibleElement = waitForVisible(element);
            visibleElement.clear();
            visibleElement.sendKeys(text);
            log.info("Entered text into element");
        });
    }
    protected String getAttribute(WebElement element, String attributeName) {
        return Allure.step("Get element attribute: " + attributeName, () -> {
            String value = waitForVisible(element).getAttribute(attributeName);
            log.info("Retrieved  attribute: {}", attributeName);
            return value;
        });
    }

    protected String getText(WebElement element) {
        return Allure.step("Get element text", () -> {
            String value = waitForVisible(element).getText().trim();
            log.info("Element text have got");
            return value;
        });
    }
    protected void scrollTo(WebElement element) {
        Allure.step("Scroll to element", () -> {
            actions.scrollToElement(element).perform();
            log.info("Scrolled to element: {}", element);});
    }
}