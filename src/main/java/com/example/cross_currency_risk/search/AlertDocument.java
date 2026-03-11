package com.example.cross_currency_risk.search;
import jakarta.persistence.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.Instant;
@Document(indexName = "risk-alerts")
public class AlertDocument {

    @Id
    private Long id;

    private String currency;
    private double exposure;
    private double limitValue;
    private String message;

    @Field(type = FieldType.Date)
    private Instant createdAt;

    public AlertDocument() {}

    public AlertDocument(Long id, String currency,
                         double exposure, double limitValue,
                         String message, Instant createdAt) {
        this.id = id;
        this.currency = currency;
        this.exposure = exposure;
        this.limitValue = limitValue;
        this.message = message;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getCurrency() { return currency; }
    public double getExposure() { return exposure; }
    public double getLimitValue() { return limitValue; }
    public String getMessage() { return message; }
    public Instant getCreatedAt() { return createdAt; }
}
