package com.example.cross_currency_risk.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class PredictionClient {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String ML_URL = "http://localhost:8001/predict";

    public double predict(List<Double> history) {

        Map<String, Object> request = Map.of(
                "history", history
        );

        Map response = restTemplate.postForObject(
                ML_URL,
                request,
                Map.class
        );

        if (response == null || response.get("predictedExposureUsd") == null) {
            return 0.0;
        }

        return Double.parseDouble(
                response.get("predictedExposureUsd").toString()
        );
    }
}
