package com.stockmodels.service;

import com.stockmodels.dto.StockAnalysisResponse;
import com.stockmodels.external.FinnhubService;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class StockAnalysisService {

    private final FinnhubService finnhubService;

    public StockAnalysisService(FinnhubService finnhubService) {
        this.finnhubService = finnhubService;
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

        return new StockAnalysisResponse(
                symbol.toUpperCase(),
                currentPrice,
                previousClose,
                priceChange,
                percentChange,
                recommendation
        );
    }
}