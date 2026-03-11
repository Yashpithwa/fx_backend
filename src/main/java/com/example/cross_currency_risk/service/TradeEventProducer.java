package com.example.cross_currency_risk.service;

import com.example.cross_currency_risk.event.TradeApprovedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import org.springframework.context.annotation.Profile;

@Profile("kafka")
@Service
public class TradeEventProducer {

    private static final String TOPIC = "fx-approved-trades";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public TradeEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishTradeApproved(TradeApprovedEvent event) {

        System.out.println("🔥 PRODUCER METHOD ENTERED");

        try {
            kafkaTemplate
                    .send(TOPIC, event)
                    .get();  // 🔥 BLOCKING for debugging

            System.out.println("✅ MESSAGE SENT TO KAFKA");

        } catch (Exception e) {
            System.out.println("❌ KAFKA SEND FAILED");
            e.printStackTrace();
        }
    }
}
