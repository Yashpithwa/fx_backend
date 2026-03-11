package com.example.cross_currency_risk.service;

import com.example.cross_currency_risk.domain.TradeAnomaly;
import com.example.cross_currency_risk.event.TradeApprovedEvent;
import com.example.cross_currency_risk.repository.ExposureHistoryRepository;
import com.example.cross_currency_risk.repository.TradeAnomalyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnomalyDetectionService {

    private final TradeAnomalyRepository tradeAnomalyRepository;
    private final ExposureHistoryRepository exposureHistoryRepository;
    private final FxRateService fxRateService;

    public AnomalyDetectionService(
            TradeAnomalyRepository tradeAnomalyRepository,
            ExposureHistoryRepository exposureHistoryRepository,
            FxRateService fxRateService
    ) {
        this.tradeAnomalyRepository = tradeAnomalyRepository;
        this.exposureHistoryRepository = exposureHistoryRepository;
        this.fxRateService = fxRateService;
    }

    public void checkForAnomaly(TradeApprovedEvent event) {

        // 🔥 Convert trade amount to USD
        double rate = fxRateService.getRate(event.getCurrency());
        double amountUsd = event.getAmount() * rate;

        // 🔥 Get recent exposure history
        List<Double> history = exposureHistoryRepository
                .findTop20ByOrderByTimestampDesc()
                .stream()
                .map(h -> h.getExposureUsd())
                .toList();

        // Not enough data → skip
        if (history.size() < 5) {
            return;
        }

        // 🔥 Calculate mean
        double mean = history.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);

        // 🔥 Calculate variance
        double variance = history.stream()
                .mapToDouble(d -> Math.pow(d - mean, 2))
                .average()
                .orElse(0);

        double stdDev = Math.sqrt(variance);

        // 🔥 Correct Z-score formula
        double zScore = stdDev == 0 ? 0 :
                Math.abs((amountUsd - mean) / stdDev);

        // ---- DEBUG (remove later) ----
        System.out.println("----- ANOMALY DEBUG -----");
        System.out.println("AmountUSD: " + amountUsd);
        System.out.println("Mean: " + mean);
        System.out.println("StdDev: " + stdDev);
        System.out.println("ZScore: " + zScore);
        System.out.println("-------------------------");
        // ------------------------------

        // 🔥 Threshold check
        if (zScore > 0.2) {

            TradeAnomaly anomaly = new TradeAnomaly();
            anomaly.setTradeId(event.getTradeId());
            anomaly.setCurrency(event.getCurrency());
            anomaly.setAmountUsd(amountUsd);
            anomaly.setReason("Unusually large trade detected (Z > 3)");

            tradeAnomalyRepository.save(anomaly);
        }
    }
}
