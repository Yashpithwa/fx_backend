package com.example.cross_currency_risk.repository;

import com.example.cross_currency_risk.domain.TradeAnomaly;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeAnomalyRepository extends JpaRepository<TradeAnomaly,Long> {
}
