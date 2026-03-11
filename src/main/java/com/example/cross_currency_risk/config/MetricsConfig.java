package com.example.cross_currency_risk.config;


import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MetricsConfig {

    public MetricsConfig(MeterRegistry registry){
        registry.config().commonTags("app","risk-platform");
    }
}
