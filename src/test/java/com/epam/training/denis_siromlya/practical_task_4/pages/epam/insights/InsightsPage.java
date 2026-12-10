package com.epam.training.denis_siromlya.practical_task_4.pages.epam.insights;


import com.epam.training.denis_siromlya.practical_task_4.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class InsightsPage extends BasePage {

    @FindBy(css = ".slider-ui-23.media-content .owl-stage-outer > .owl-stage")
    private WebElement carouselStage;

    private static final By ACTIVE_TITLE = By.cssSelector(
            ".slider-ui-23.media-content .owl-item.active:not(.cloned) .text-ui-23 p"
    );

    @FindBy(css = ".slider-ui-23.media-content .owl-item.active:not(.cloned) a.slider-cta-link")
    private WebElement readMoreButton;

    public InsightsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getActiveSlideTitle() {
        return wait.until(driver -> {
            String title = driver.findElement(ACTIVE_TITLE).getText().trim();
            return title.isEmpty() ? null : title;
        });
    }

    public InsightsPage swipe() {
        String previousTitle = getActiveSlideTitle();

        actions.moveToElement(carouselStage)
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

        return this;
    }

    public ArticlePage openActiveArticle() {
        click(readMoreButton);
        return new ArticlePage(driver);
    }
}