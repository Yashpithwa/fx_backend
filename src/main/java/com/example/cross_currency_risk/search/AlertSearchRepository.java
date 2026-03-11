package com.example.cross_currency_risk.search;


import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface AlertSearchRepository extends ElasticsearchRepository<AlertDocument,Long> {

    List<AlertDocument> findByCurrency(String currency);
}
