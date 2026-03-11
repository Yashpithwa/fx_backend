package com.example.cross_currency_risk.domain;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "trade_anomalies")
public class TradeAnomaly {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tradeId;
    private String currency;
    private double amountUsd;
    private String reason;
    private Instant detectedAt;

    @PrePersist
    public void onCreate(){
        this.detectedAt=Instant.now();
    }

    public Long getTradeId(){return tradeId;}
    public String getCurrency(){return currency;}
    public double getAmountUsd(){return amountUsd;}
    public String getReason(){return reason;}

    public void setTradeId(Long tradeId){this.tradeId=tradeId;}
    public void setCurrency(String currency){this.currency=currency;}
    public void setAmountUsd(double amountUsd){this.amountUsd=amountUsd;}
    public void setReason(String reason){this.reason=reason;}
}
