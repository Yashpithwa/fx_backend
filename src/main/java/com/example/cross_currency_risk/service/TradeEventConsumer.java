package com.example.cross_currency_risk.service;

import com.example.cross_currency_risk.domain.ProcessedEvent;
import com.example.cross_currency_risk.event.TradeApprovedEvent;
import com.example.cross_currency_risk.repository.ProcessedEventRepository;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Profile("kafka")
@Service
public class TradeEventConsumer {
    private final ExposureService exposureService;
    private final ProcessedEventRepository processedEventRepository;
    private final Counter consumedEvents;

    public TradeEventConsumer(ExposureService exposureService,
                              ProcessedEventRepository processedEventRepository,
                              MeterRegistry meterRegistry) {

        this.exposureService = exposureService;
        this.processedEventRepository = processedEventRepository;

        this.consumedEvents = Counter.builder("trade.events.consumed")
                .description("Number of FX trade events consumed")
                .tag("topic", "fx-approved-trades")
                .register(meterRegistry);
    }

    @KafkaListener(
            topics = "fx-approved-trades",
            groupId = "risk-engine-group"
    )
    public void consume(TradeApprovedEvent event) {

        System.out.println("🔥 CONSUMER RECEIVED EVENT: " + event.getTradeId());

        // Idempotency check
        if (processedEventRepository.existsByTradeId(event.getTradeId())) {
            System.out.println("⚠ Event already processed");
            return;
        }

        // Apply exposure logic
        exposureService.applyTradeEvent(event);

        // Save processed event
        ProcessedEvent processedEvent =
                new ProcessedEvent(event.getTradeId());

        processedEventRepository.save(processedEvent);

        // Increment metric
        consumedEvents.increment();

        System.out.println("✅ EVENT PROCESSED SUCCESSFULLY");
    }
}
