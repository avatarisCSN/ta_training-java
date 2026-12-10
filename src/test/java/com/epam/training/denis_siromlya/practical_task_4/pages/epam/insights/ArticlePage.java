package com.epam.training.denis_siromlya.practical_task_4.pages.epam.insights;



import com.epam.training.denis_siromlya.practical_task_4.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ArticlePage extends BasePage {

    @FindBy(css = "main h1")
    private WebElement articleTitle;

    public ArticlePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getArticleTitle() {
        return wait.until(driver -> {
            String title = articleTitle.getText().trim();
            return title.isEmpty() ? null : title;
        });
    }
}
