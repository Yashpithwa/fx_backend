package com.example.cross_currency_risk.controller;


import com.example.cross_currency_risk.domain.ExposureHistory;
import com.example.cross_currency_risk.repository.ExposureHistoryRepository;
import com.example.cross_currency_risk.service.PredictionClient;
import jakarta.persistence.GeneratedValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/risk/predict")
public class PredictionController {

    private final ExposureHistoryRepository exposureHistoryRepository;
    private final PredictionClient predictionClient;

    public PredictionController(
            ExposureHistoryRepository exposureHistoryRepository,
            PredictionClient predictionClient
    ){
        this.exposureHistoryRepository=exposureHistoryRepository;
        this.predictionClient=predictionClient;
    }

    @GetMapping
    public Map<String,Object> predict(){

        List<Double> history = exposureHistoryRepository
                .findTop20ByOrderByTimestampDesc()
                .stream()
                .map(ExposureHistory::getExposureUsd)
                .toList();

        if(history.isEmpty()){
            return Map.of(
                    "currentExposureUsd", 0,
                    "predictedExposureUsd", 0
            );
        }

        double predicted = predictionClient.predict(history);

        return Map.of(
                "currentExposureUsd", history.get(0),
                "predictedExposureUsd", predicted
        );
    }

}
