package test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BaseTest {
    private static final String PAGE_URL =
            "https://the-internet.herokuapp.com/dynamic_loading/1";
    private static final String PAGE_URL1 =
            "https://the-internet.herokuapp.com";
    static final String urlLink = "https://the-internet.herokuapp.com";
    private WebDriver driver;
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    @Test
    void  shouldDisplayHelloWorldAfterLoadingFinishes() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(PAGE_URL);
        driver.findElement(By.cssSelector("#start button"))
                .click();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);
        wait.until(ExpectedConditions
                .invisibilityOfElementLocated(By.id("loading")));
        String actualText = wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(By.cssSelector("#finish h4")))
                .getText();
        assertEquals("Hello World!", actualText);
    }

    @Test
    void tagTest1() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(PAGE_URL1);
        List<WebElement> elements = driver.findElements(By.tagName("a"));
        System.out.println("Количество элементов: " + elements.size());
        for (WebElement element : elements) {
            System.out.println(element.getText() + " - " + element.getTagName());
        }
    }

    @ParameterizedTest
    @CsvSource({
            "https://the-internet.herokuapp.com/?utm_source=chatgpt.com, h3",
            "https://the-internet.herokuapp.com/login, input",
            "https://the-internet.herokuapp.com/checkboxes, input",
            "https://the-internet.herokuapp.com/dropdown, select",
    })
    void testTagsNames(String url, String tagName) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        List<WebElement> elements = driver.findElements(By.tagName(tagName));
        System.out.println("Количество элементов: " + elements.size());
        for (WebElement element : elements) {
            System.out.println(element.getText() + " - " + element.getTagName());
        }
        assertFalse(elements.isEmpty(), "Элементы не найдены");
    }

    @ParameterizedTest
    @ValueSource(strings = {"A/B Testing","Add/Remove Elements", "Checkboxes", "Dropdown", "Form Authentication"})
    void testLinkText(String linkText) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(urlLink);
        List<WebElement> elements = driver.findElements(By.linkText(linkText));
        System.out.println("Количество элементов: " + elements.size());
        for (WebElement element : elements) {
            System.out.println(element.getText() + " - " + element.getTagName());
        }
        assertFalse(elements.isEmpty(), "Элементы не найдены");
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
