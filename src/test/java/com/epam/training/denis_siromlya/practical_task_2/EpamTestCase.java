package com.epam.training.denis_siromlya.practical_task_2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.Job;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EpamTestCase {
    private WebDriver driver;
    static final String urlLink = "https://www.epam.com/";
    static final String cssSelector2 = "div#onetrust-button-group>button[id='onetrust-accept-btn-handler']";
    static final String cssSelector3 = "li.top-navigation__item.epam>" +
            "span.top-navigation__item-text>" +
            "a.top-navigation__item-link.js-op[href='/careers']";
    static final String cssSelector4 = "div.pinned-button a.button-body[href^='https://careers.epam.com/en/jobs']";
    static final String cssSelector5_1 = "[data-testid='dropdown-value']";
    static final String cssSelector5_2 = "input[aria-label='Choose your country']";
    static final String cssSelector6 = "input[name='search'][placeholder='Search by Role or Keyword']" +
            "[data-testid='search-input']";
    static final String cssSelector7 = "input[type='checkbox'][name='vacancy_type-Remote']";
    static final String cssSelector7_label = "input[name='vacancy_type-Remote'] + label";
    static final String cssSelector8 ="button[name='submit_search_box_button'][type='submit']";

    @Test
    void testEpam() throws Exception{
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.get(urlLink);
        //2
        {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(cssSelector2)
            )).click();
        }
        //3
        {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(cssSelector3)
            )).click();
        }
        //4
        {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(cssSelector4)
            )).click();
        }
        //4_2
        {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(cssSelector2)
            )).click();
        }
        //5
        {
            By selectedLocationLocator = By.cssSelector(cssSelector5_1);
            WebElement selectedLocation = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(selectedLocationLocator)
            );

            if (!selectedLocation.getText().equals("All available countries")) {

                WebElement locationInput = driver.findElement(
                        By.cssSelector(cssSelector5_2)
                );

                locationInput.click();
                locationInput.sendKeys("All");
                locationInput.sendKeys(Keys.ENTER);

                wait.until(ExpectedConditions.textToBePresentInElementLocated(
                        selectedLocationLocator,
                        "All available countries"
                ));
            }
        }
        //7
        {
            WebElement remoteCheckbox = driver.findElement(
                    By.cssSelector(cssSelector7)
            );

            WebElement remoteLabel = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector(cssSelector7_label)
                    )
            );

            if (!remoteCheckbox.isSelected()) {
                remoteLabel.click();
            }
        }
        //6
        {
            WebElement search = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector(cssSelector6)
                    )
            );
            search.clear();
            search.sendKeys("Java");
        }
        //8
        {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(cssSelector8)
            )).click();
        }

//        List<WebElement> jobCards = driver.findElements(
//                By.cssSelector("div.JobCard_panel__gTD7e")
//        );
        //9
        Job latest = null;
        {
            List<Job> jobs = loadJobs();
            latest = sortAndCompareJobs(jobs);
            String selector = "a[data-testid='job-card-link'][data-event-result^='"
                    + latest.name() + "']";
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(selector)))
                    .click();
        }
        //10
        {
            String applySelector = "button[data-testid='buttonComponent']"
                    + "[data-event-result^='" + latest.name() + "']";
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(applySelector)))
                    .click();
        }
        //11
        {
            String description = driver.findElement(
                    By.cssSelector("[data-testid='job-description']")
            ).getText();

            Assertions.assertTrue(
                    description.contains("Java"),
                    "Expected programming language Java was not found"
            );
        }

    }
    private List<Job> loadJobs() throws Exception {

        String apiUrl = "https://careers.epam.com/api/jobs/v2/search/" +
                "careers-i18n?facets=vacancy_type%3Dremote" +
                "&from=0&lang=en&q=java&size=10" +
                "&sortBy=hot%3Brelocation%3Dasc&websiteLocale=en-us";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "API request failed: " + response.statusCode()
            );
        }

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());

        JsonNode jobsNode = root.path("data").path("jobs");

        List<Job> jobs = new ArrayList<>();

        for (JsonNode node : jobsNode) {

            Job job = new Job(
                    node.path("uid").asText(),
                    node.path("name").asText(),
                    Instant.parse(node.path("created_at").asText()),
                    node.path("seo").path("url").asText()
            );

            jobs.add(job);
        }

        return jobs;
    }

    private Job sortAndCompareJobs(List<Job> jobs) {

        System.out.println("\n========== BEFORE SORT ==========");

        jobs.forEach(job ->
                System.out.println(
                        job.name() + " | " + job.createdAt()
                )
        );

        // Проверяем, был ли исходный список отсортирован
        boolean alreadySorted = true;

        for (int i = 0; i < jobs.size() - 1; i++) {

            if (jobs.get(i).createdAt()
                    .isBefore(jobs.get(i + 1).createdAt())) {

                alreadySorted = false;
                break;
            }
        }

        System.out.println("\nOriginal list sorted: " + alreadySorted);

        // Создаём копию и сортируем по убыванию даты
        List<Job> sortedJobs = new ArrayList<>(jobs);

        sortedJobs.sort(
                Comparator.comparing(Job::createdAt).reversed()
        );

        System.out.println("\n========== AFTER SORT ==========");

        sortedJobs.forEach(job ->
                System.out.println(
                        job.name() + " | " + job.createdAt()
                )
        );

        // Сравниваем последовательность идентификаторов
        boolean sameOrder = true;

        for (int i = 0; i < jobs.size(); i++) {

            if (!jobs.get(i).uid().equals(sortedJobs.get(i).uid())) {
                sameOrder = false;
                break;
            }
        }

        System.out.println("\nSame order: " + sameOrder);

        Job latestJob = sortedJobs.get(0);

        System.out.println("\n========== LATEST VACANCY ==========");
        System.out.println("Name: " + latestJob.name());
        System.out.println("Date: " + latestJob.createdAt());
        System.out.println("URL: " + latestJob.url());
        return latestJob;
    }

}
