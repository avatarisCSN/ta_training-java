package com.epam.training.denis_siromlya.practical_task_3_4.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ArticlePage {
    @FindBy(css = "main h1")
    private WebElement articleTitle;
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;
    public ArticlePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);

        PageFactory.initElements(driver, this);
    }
    public String getArticleTitle() {
        System.out.println("URL: " + driver.getCurrentUrl());
        return wait.until(driver -> {
            String title = articleTitle.getText().trim();
            return title.isEmpty() ? null : title;
        });
    }
}
