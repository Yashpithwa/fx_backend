package com.example.cross_currency_risk.service;


import com.example.cross_currency_risk.domain.CurrencyExposure;
import com.example.cross_currency_risk.domain.RiskLimit;

import com.example.cross_currency_risk.repository.RiskLimitRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;



@Service
public class RiskLimitService {

    private static final String LIMIT_KEY="RISK_LIMIT_USD";
    private final RiskLimitRepository repository;

    private final RedisTemplate<String,Object> redisTemplate;

    public RiskLimitService(RiskLimitRepository repository,
                            RedisTemplate<String,Object> redisTemplate) {
        this.repository = repository;
        this.redisTemplate=redisTemplate;
    }

    public double getUsdLimit(){

        Object cached = redisTemplate.opsForValue().get(LIMIT_KEY);
        if(cached!=null){
            return (double) cached;
        }

        double limit = repository.findByCurrency("USD")
                .map(l->l.getMaxExposure())
                .orElse(Double.MAX_VALUE);

        redisTemplate.opsForValue().set(LIMIT_KEY,limit);
        return  limit;
    }

    public RiskLimit getLimitForCurrency(String currency) {
        return repository.findByCurrency(currency).orElse(null);
    }

    public boolean isBreachedUsd(double exposureUsd, RiskLimit limit) {
        return limit != null &&
                Math.abs(exposureUsd) > limit.getMaxExposure();
    }
}
