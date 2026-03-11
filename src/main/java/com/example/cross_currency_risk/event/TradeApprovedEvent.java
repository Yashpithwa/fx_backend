package com.example.cross_currency_risk.event;

import com.example.cross_currency_risk.domain.TradeType;

import java.time.Instant;

public class TradeApprovedEvent {

    private Long tradeId;
    private String currency;
    private double amount;
    private TradeType type;
    private Instant approvedAt;

    // ✅ REQUIRED for Jackson
    public TradeApprovedEvent() {
    }

    public TradeApprovedEvent(
            Long tradeId,
            String currency,
            double amount,
            TradeType type,
            Instant approvedAt
    ) {
        this.tradeId = tradeId;
        this.currency = currency;
        this.amount = amount;
        this.type = type;
        this.approvedAt = approvedAt;
    }

    public Long getTradeId() { return tradeId; }
    public String getCurrency() { return currency; }
    public double getAmount() { return amount; }
    public TradeType getType() { return type; }
    public Instant getApprovedAt() { return approvedAt; }

    // Optional but good practice
    public void setTradeId(Long tradeId) { this.tradeId = tradeId; }
    public void setCurrency(String currency) { this.currency = currency; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setType(TradeType type) { this.type = type; }
    public void setApprovedAt(Instant approvedAt) { this.approvedAt = approvedAt; }
}
