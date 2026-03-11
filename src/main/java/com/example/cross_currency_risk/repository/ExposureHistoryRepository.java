package com.example.cross_currency_risk.repository;

import com.example.cross_currency_risk.domain.ExposureHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExposureHistoryRepository
        extends JpaRepository<ExposureHistory, Long> {

    // 🔥 Last 20 exposure records (latest first)
    List<ExposureHistory> findTop20ByOrderByTimestampDesc();

}
