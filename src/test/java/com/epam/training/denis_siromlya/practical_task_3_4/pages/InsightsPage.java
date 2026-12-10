package com.epam.training.denis_siromlya.practical_task_3_4.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InsightsPage {
    @FindBy(css = ".slider-ui-23.media-content .owl-stage-outer > .owl-stage")
    private WebElement carouselStage;
    @FindBy(css = ".slider-ui-23.media-content .owl-item:not(.cloned)")
    private List<WebElement> originalSlides;
    private static final By Active_Title = By.cssSelector(
            ".slider-ui-23.media-content .owl-item.active:not(.cloned) .text-ui-23 p"
    );
    @FindBy(css = ".slider-ui-23__owl-root.slider--loaded.slider--drag")
    private WebElement carouselRoot;
    @FindBy(css = ".slider-ui-23.media-content .owl-item.active:not(.cloned) a.slider-cta-link")
    private WebElement readMoreButton;
    private final WebDriver driver;
    private final Actions actions;
    private final WebDriverWait wait;
    public InsightsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);

        PageFactory.initElements(driver, this);
    }
    public String getActiveSlideTitle() {
        return wait.until(driver -> {
            String title = driver.findElement(Active_Title).getText().trim();
            return title.isEmpty() ? null : title;
        });
    }
    public void swipe() {
        String previousTitle = getActiveSlideTitle();

        actions
                .moveToElement(carouselStage)
                .clickAndHold()
                .pause(Duration.ofMillis(300))
                .moveByOffset(-100, 0)
                .pause(Duration.ofMillis(100))
                .moveByOffset(-100, 0)
                .pause(Duration.ofMillis(500))
                .release()
                .perform();

        System.out.println("Before: " + previousTitle);
        System.out.println("After: " + getActiveSlideTitle());

        wait.until(driver ->
                !getActiveSlideTitle().equals(previousTitle)
        );

    }
    public ArticlePage openActiveArticle() {
        wait.until(ExpectedConditions.elementToBeClickable(readMoreButton))
                .click();
        return new ArticlePage(driver);
    }
}
