package com.example.apify.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ApifyService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String BASE_URL = "https://api.apify.com/v2";

    private HttpHeaders getHeaders(String apiKey) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    public String getActors(String apiKey) {
        HttpEntity<String> entity = new HttpEntity<>(getHeaders(apiKey));
        return restTemplate.exchange(BASE_URL + "/acts", HttpMethod.GET, entity, String.class).getBody();
    }

    public String getActorSchema(String apiKey, String actorId) {
        HttpEntity<String> entity = new HttpEntity<>(getHeaders(apiKey));
        return restTemplate.exchange(BASE_URL + "/acts/" + actorId, HttpMethod.GET, entity, String.class).getBody();
    }

    public String runActor(String apiKey, String actorId, Map<String, Object> input) {
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(input, getHeaders(apiKey));
        return restTemplate.exchange(BASE_URL + "/acts/" + actorId + "/runs?waitForFinish=1",
                HttpMethod.POST, entity, String.class).getBody();
    }
}
