package com.epam.training.denis_siromlya.practical_task_4.pages.epam;



import com.epam.training.denis_siromlya.practical_task_4.base.BasePage;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.insights.InsightsPage;
import com.epam.training.denis_siromlya.practical_task_4.utils.ConfigurationManager;
import com.epam.training.denis_siromlya.practical_task_4.pages.epam.careers.CareersPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    private static final String URL =
            ConfigurationManager.getRequired("epam.url");

    // Cookies
    @FindBy(css = "div#onetrust-button-group>button[id='onetrust-accept-btn-handler']")
    private WebElement acceptCookiesButton;

    // Navigation
    @FindBy(css = "li.top-navigation__item.epam>span.top-navigation__item-text>a.top-navigation__item-link.js-op[href='/careers']")
    private WebElement careersButton;

    @FindBy(css = "ul.top-navigation__row > li:nth-child(3).top-navigation__item > span.top-navigation__item-text > a")
    private WebElement insightsButton;

    // Footer
    @FindBy(css = "#wrapper > div.footer-container.iparsys.parsys")
    private WebElement footer;

    @FindBy(css = "div.footer.section > footer > div > div > div.footer-links > div.policies > div > ul.ul.policies-right > li:nth-child(4) > a")
    private WebElement ethicalConductLink;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public HomePage open() {
        navigateTo(URL);
        return this;
    }

    public HomePage acceptCookies() {
        click(acceptCookiesButton);
        return this;
    }

    public CareersPage openCareers() {
        click(careersButton);
        return new CareersPage(driver);
    }

    public InsightsPage openInsights() {
        click(insightsButton);
        return new InsightsPage(driver);
    }

    public HomePage scrollToFooter() {
        scrollTo(footer);
        return this;
    }

    public void downloadCodeOfEthicalConduct() {
        click(ethicalConductLink);
    }
}