package com.example.cross_currency_risk.controller;


import com.example.cross_currency_risk.domain.ExposureHistory;
import com.example.cross_currency_risk.repository.ExposureHistoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/risk/exposure")
public class ExposureHistoryController {

    private final ExposureHistoryRepository repository;

    public ExposureHistoryController(ExposureHistoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/history")
    public List<ExposureHistory> getHistory() {
        return repository.findTop20ByOrderByTimestampDesc();
    }
}