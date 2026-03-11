package com.example.cross_currency_risk.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NewsService {

    @Value("${news.api.key}")
    private String apiKey;

    public Object getMarketNews() {

        String url =
                "https://newsapi.org/v2/everything?q=forex OR currency OR USD OR EUR&language=en&pageSize=10";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);
        headers.set("User-Agent", "Mozilla/5.0");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Object> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, Object.class);

        return response.getBody();
    }
}