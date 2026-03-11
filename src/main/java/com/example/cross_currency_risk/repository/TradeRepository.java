package com.example.cross_currency_risk.repository;

import com.example.cross_currency_risk.domain.Trade;
import com.example.cross_currency_risk.domain.TradeStatus;
import org.springframework.data.jpa.repository.JpaRepository;



import java.util.List;

public interface TradeRepository extends JpaRepository<Trade, Long> {

    List<Trade> findByStatus(TradeStatus status);

    List<Trade> findByCreatedBy(String email);
}
