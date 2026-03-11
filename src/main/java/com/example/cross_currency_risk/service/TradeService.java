package com.example.cross_currency_risk.service;

import com.example.cross_currency_risk.domain.Trade;
import com.example.cross_currency_risk.domain.TradeStatus;
import com.example.cross_currency_risk.domain.TradeType;
import com.example.cross_currency_risk.event.TradeApprovedEvent;
import com.example.cross_currency_risk.repository.TradeRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TradeService {

    private final TradeRepository tradeRepository;
    private final ExposureService exposureService;
    private final TradeEventProducer tradeEventProducer;

    public TradeService(TradeRepository tradeRepository,
                        ExposureService exposureService,
                        TradeEventProducer tradeEventProducer) {
        this.tradeRepository = tradeRepository;
        this.exposureService = exposureService;
        this.tradeEventProducer = tradeEventProducer;
    }

    public Trade createTrade(String currency,
                             double amount,
                             TradeType type,
                             String traderEmail) {

        Trade trade = new Trade();
        trade.setCurrency(currency);
        trade.setAmount(amount);
        trade.setType(type);
        trade.setCreatedBy(traderEmail);

        return tradeRepository.save(trade);
    }

    public List<Trade> getPendingTrades() {
        return tradeRepository.findByStatus(TradeStatus.PENDING);
    }

    public List<Trade> getTradesByUser(String email) {
        return tradeRepository.findByCreatedBy(email);
    }
    public Trade approveTrade(Long tradeId) {

        System.out.println("🚀 APPROVE METHOD CALLED");

        Trade trade = tradeRepository.findById(tradeId)
                .orElseThrow(() -> new RuntimeException("Trade not found"));

        if (trade.getStatus() != TradeStatus.PENDING) {
            throw new RuntimeException("Only PENDING trades allowed");
        }

        trade.setStatus(TradeStatus.APPROVED);
        Trade savedTrade = tradeRepository.save(trade);

        System.out.println("📤 CALLING PRODUCER");

        tradeEventProducer.publishTradeApproved(
                new TradeApprovedEvent(
                        savedTrade.getId(),
                        savedTrade.getCurrency(),
                        savedTrade.getAmount(),
                        savedTrade.getType(),
                        Instant.now()
                )
        );

        // ❌ NO exposure update here anymore

        return savedTrade;
    }


    public Trade rejectTrade(Long tradeId) {

        Trade trade = tradeRepository.findById(tradeId)
                .orElseThrow(() -> new RuntimeException("Trade not found"));

        if (trade.getStatus() != TradeStatus.PENDING) {
            throw new RuntimeException("Only PENDING trades can be rejected");
        }

        trade.setStatus(TradeStatus.REJECTED);
        return tradeRepository.save(trade);
    }
}
