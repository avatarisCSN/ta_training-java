package org.example;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class API {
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

    private void sortAndCompareJobs(List<Job> jobs) {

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
    }
}
