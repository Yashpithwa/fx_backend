package com.example.cross_currency_risk.domain;

import jakarta.persistence.*;


import jakarta.persistence.*;

@Entity
@Table(name = "risk_limits")
public class RiskLimit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String currency;   // USD, EUR

    private double maxExposure;

    public RiskLimit() {}

    public RiskLimit(String currency, double maxExposure) {
        this.currency = currency;
        this.maxExposure = maxExposure;
    }

    public Long getId() { return id; }
    public String getCurrency() { return currency; }
    public double getMaxExposure() { return maxExposure; }

    public void setCurrency(String currency) { this.currency = currency; }
    public void setMaxExposure(double maxExposure) {
        this.maxExposure = maxExposure;
    }
}
