package com.example.cross_currency_risk.controller;

import com.example.cross_currency_risk.domain.Alert;
import com.example.cross_currency_risk.repository.AlertRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/risk/alerts")
public class AlertController {

    private final AlertRepository repository;

    public AlertController(AlertRepository repository) {
        this.repository = repository;
    }

    // 🔹 Get all alerts
    @GetMapping
    public ResponseEntity<List<Alert>> getAlerts() {
        return ResponseEntity.ok(repository.findAll());
    }

    // 🔥 Currency-wise stats for chart
    @GetMapping("/stats")
    public ResponseEntity<List<Map<String, Object>>> getStats() {

        List<Object[]> results = repository.countAlertsByCurrency();

        List<Map<String, Object>> response = results.stream()
                .map(r -> Map.of(
                        "currency", r[0],
                        "count", r[1]
                ))
                .toList();

        return ResponseEntity.ok(response);
    }
}