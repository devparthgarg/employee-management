package dev.parth.employeemanagement.service;

import dev.parth.employeemanagement.model.Todo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Slf4j
@Service
public class ImageLoader {

    private final RestClient restClient;

    public ImageLoader(RestClient externalApiClient) {
        this.restClient = externalApiClient;
    }

    // GET Request with Path & Query Parameters
    @Scheduled(cron = "*/5 * * * * *")
    public void getUser() {
        Todo response= restClient.get()
                .uri("/posts/1")
                .retrieve().body(Todo.class);

        log.info(response.getTitle());
    }


    public void imageLoader(){
        log.info("loading image");
    }
}
