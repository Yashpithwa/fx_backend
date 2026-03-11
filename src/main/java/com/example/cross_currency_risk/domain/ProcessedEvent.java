package com.example.cross_currency_risk.domain;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(
        name="processed_event",
        uniqueConstraints = @UniqueConstraint(columnNames = "tradeId")
)
public class ProcessedEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tradeId;
    private Instant processedAt;

    public ProcessedEvent(){}

    public ProcessedEvent(Long tradeId){
        this.tradeId=tradeId;
        this.processedAt=Instant.now();
    }

    public Long getTradeId(){return tradeId;}
}
