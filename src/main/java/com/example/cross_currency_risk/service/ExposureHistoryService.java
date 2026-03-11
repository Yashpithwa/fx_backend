package com.example.cross_currency_risk.service;



import com.example.cross_currency_risk.domain.ExposureHistory;

import com.example.cross_currency_risk.repository.ExposureHistoryRepository;
import org.springframework.stereotype.Service;

@Service
public class ExposureHistoryService {

    private final ExposureHistoryRepository repository;

    public ExposureHistoryService(ExposureHistoryRepository repository) {
        this.repository = repository;
    }

    public void saveHistory(double exposureUsd) {
        repository.save(new ExposureHistory(exposureUsd));
    }
}
