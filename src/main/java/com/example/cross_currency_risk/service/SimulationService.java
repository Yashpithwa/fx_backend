package com.example.cross_currency_risk.service;


import com.example.cross_currency_risk.domain.CurrencyExposure;
import com.example.cross_currency_risk.domain.RiskLimit;
import com.example.cross_currency_risk.domain.SimulationResult;
import com.example.cross_currency_risk.domain.TradeType;
import com.example.cross_currency_risk.repository.CurrencyExposureRepository;
import org.springframework.stereotype.Service;

@Service
public class SimulationService {

    private static final String BASE = "USD";

    private final CurrencyExposureRepository exposureRepository;
    private final RiskLimitService riskLimitService;
    private final FxRateService fxRateService;

    public SimulationService(
            CurrencyExposureRepository exposureRepository,
            RiskLimitService riskLimitService,
            FxRateService fxRateService
    ) {
        this.exposureRepository = exposureRepository;
        this.riskLimitService = riskLimitService;
        this.fxRateService = fxRateService;
    }

    public SimulationResult simulate(
            String tradeCurrency,
            double amount,
            TradeType type
    ) {

        // 🔹 Current USD exposure
        double currentExposureUsd = exposureRepository
                .findByBaseCurrency(BASE)
                .map(CurrencyExposure::getExposureUsd)
                .orElse(0.0);

        // 🔹 FX convert simulated trade → USD
        double rate = fxRateService.getRate(tradeCurrency);
        double amountInUsd = amount * rate;

        double simulatedExposure =
                type == TradeType.BUY
                        ? currentExposureUsd + amountInUsd
                        : currentExposureUsd - amountInUsd;

        RiskLimit limit = riskLimitService.getLimitForCurrency(BASE);
        double limitValue = limit != null ? limit.getMaxExposure() : 0;

        boolean breached =
                limit != null &&
                        Math.abs(simulatedExposure) > limitValue;

        return new SimulationResult(
                BASE,
                currentExposureUsd,
                simulatedExposure,
                limitValue,
                breached
        );
    }
}
