package com.example.cross_currency_risk.service;

import com.example.cross_currency_risk.domain.*;
import com.example.cross_currency_risk.event.TradeApprovedEvent;
import com.example.cross_currency_risk.repository.CurrencyExposureRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ExposureService {

    private static final String BASE = "USD";

    private final CurrencyExposureRepository exposureRepository;
    private final FxRateService fxRateService;
    private final RiskLimitService riskLimitService;
    private final AlertService alertService;
    private final ExposureHistoryService exposureHistoryService;

    public ExposureService(
            CurrencyExposureRepository exposureRepository,
            FxRateService fxRateService,
            RiskLimitService riskLimitService,
            AlertService alertService,
            ExposureHistoryService exposureHistoryService
    ) {
        this.exposureRepository = exposureRepository;
        this.fxRateService = fxRateService;
        this.riskLimitService = riskLimitService;
        this.alertService = alertService;
        this.exposureHistoryService = exposureHistoryService;
    }

    @Transactional
    public void applyTradeEvent(TradeApprovedEvent event) {

        System.out.println("🔥 APPLY TRADE EVENT CALLED");

        // ✅ FIX: Always ensure row exists in DB
        CurrencyExposure exposure = exposureRepository
                .findByBaseCurrency(BASE)
                .orElseGet(() -> {
                    CurrencyExposure newExposure =
                            new CurrencyExposure(BASE, 0.0);
                    return exposureRepository.save(newExposure);
                });

        double amountUsd;

        if (event.getCurrency().equalsIgnoreCase("USD")) {
            amountUsd = event.getAmount();
        } else {
            double rate = fxRateService.getRate(event.getCurrency());
            amountUsd = event.getAmount() / rate;
        }

        double updated =
                event.getType() == TradeType.BUY
                        ? exposure.getExposureUsd() + amountUsd
                        : exposure.getExposureUsd() - amountUsd;

        exposure.setExposureUsd(updated);
        exposureRepository.save(exposure);

        System.out.println("✅ UPDATED EXPOSURE: " + updated);

        // ✅ Save history properly
        exposureHistoryService.saveHistory(updated);

        RiskLimit limit = riskLimitService.getLimitForCurrency(BASE);

        if (limit != null &&
                riskLimitService.isBreachedUsd(updated, limit)) {

            alertService.createUsdLimitBreachAlert(
                    BASE,
                    updated,
                    limit.getMaxExposure()
            );
        }
    }
}