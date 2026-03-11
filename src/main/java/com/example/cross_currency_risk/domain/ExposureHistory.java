package com.example.cross_currency_risk.domain;



import jakarta.persistence.*;

import java.time.Instant;
@Entity
@Table(name="exposure_history")
public class ExposureHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double exposureUsd;

    private Instant timestamp;

    public ExposureHistory(double exposureUsd){
        this.exposureUsd = exposureUsd;
        this.timestamp = Instant.now();
    }

    protected ExposureHistory(){}

    public double getExposureUsd() {
        return exposureUsd;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public Long getId() {
        return id;
    }
}
