package com.stockmodels.service;

import com.stockmodels.dto.StockAnalysisResponse;
import com.stockmodels.exception.AnalysisNotFoundException;
import com.stockmodels.external.FinnhubService;
import com.stockmodels.repository.AnalysisRepository;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StockAnalysisService {

    private final FinnhubService finnhubService;

    private final AnalysisRepository analysisRepository;


    public StockAnalysisService(FinnhubService finnhubService, AnalysisRepository analysisRepository) {
        this.finnhubService = finnhubService;
        this.analysisRepository = analysisRepository;

    }

    public StockAnalysisResponse getAnalysisById(Long id) {
        return analysisRepository.findById(id).orElseThrow(() -> new AnalysisNotFoundException(id));
    }

    public void deleteAnalysisById(Long id) {
        analysisRepository.deleteById(id);
    }

    public StockAnalysisResponse analyze(String symbol) {
        JSONObject data = finnhubService.fetchStockData(symbol);

        if (data == null) {
            return null;
        }

        double currentPrice = data.getDouble("c");
        double previousClose = data.getDouble("pc");
        double priceChange = data.getDouble("d");
        double percentChange = data.getDouble("dp");

        String recommendation;

        if (percentChange > 1) {
            recommendation = "BUY";
        } else if (percentChange < -1) {
            recommendation = "SELL";
        } else {
            recommendation = "HOLD";
        }

        StockAnalysisResponse response= new StockAnalysisResponse(
                symbol.toUpperCase(),
                currentPrice,
                previousClose,
                priceChange,
                percentChange,
                recommendation
        );
        return analysisRepository.save(response);
    }
    public List<StockAnalysisResponse>  getAllAnalyses() {
        return analysisRepository.findALL();
    }
}