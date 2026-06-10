package com.stockmodels.repository;


import com.stockmodels.dto.StockAnalysisResponse;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class AnalysisRepository {
    private final Map<Long, StockAnalysisResponse> storage = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public StockAnalysisResponse save(StockAnalysisResponse analysis) {
        Long id = idCounter.getAndIncrement();
        analysis.setId(id);
        storage.put(id, analysis);
        return analysis;
    }

    public List<StockAnalysisResponse> findALL() {
        return new ArrayList<>(storage.values());
    }

    public Optional<StockAnalysisResponse> findById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }

}
