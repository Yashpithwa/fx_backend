package com.example.cross_currency_risk.controller;


import com.example.cross_currency_risk.search.AlertDocument;
import com.example.cross_currency_risk.search.AlertSearchRepository;
import jakarta.persistence.GeneratedValue;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/risk/alerts/search")
public class AlertSearchController {

    private final AlertSearchRepository alertSearchRepository;

    public AlertSearchController( AlertSearchRepository alertSearchRepository){
        this.alertSearchRepository=alertSearchRepository;
    }
    @GetMapping("/currency/{currency}")
    public ResponseEntity<List<AlertDocument>> searchByCurrency(
            @PathVariable String currency
    ){
        return ResponseEntity.ok(alertSearchRepository.findByCurrency(currency));
    }
}
