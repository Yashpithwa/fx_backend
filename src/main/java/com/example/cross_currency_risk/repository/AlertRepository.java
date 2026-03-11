package com.example.cross_currency_risk.repository;

import com.example.cross_currency_risk.domain.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    @Query("""
        SELECT a.currency, COUNT(a)
        FROM Alert a
        GROUP BY a.currency
    """)
    List<Object[]> countAlertsByCurrency();
}