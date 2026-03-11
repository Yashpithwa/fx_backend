package com.example.cross_currency_risk.controller;


import com.example.cross_currency_risk.domain.TradeAnomaly;
import com.example.cross_currency_risk.repository.TradeAnomalyRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/risk/anomalies")
public class AnomalyController {

    private final TradeAnomalyRepository tradeAnomalyRepository;

    public AnomalyController(TradeAnomalyRepository tradeAnomalyRepository){
        this.tradeAnomalyRepository=tradeAnomalyRepository;
    }

    @GetMapping
    public List<TradeAnomaly> getAll(){
        return tradeAnomalyRepository.findAll();
    }
}
