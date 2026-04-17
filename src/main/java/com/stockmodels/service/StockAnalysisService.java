package com.stockmodels.service;

import com.stockmodels.api.StockMarketAPI;
import com.stockmodels.model.*;
import org.json.JSONObject;


public class StockAnalysisService {
    private final StockMarketAPI api = new StockMarketAPI();
    public StockAnalysis analyze(String symbol) {
        JSONObject data = api.fetchStockData(symbol);

        if (data == null) return null;

        double dp = data.optDouble("dp", 0.0);
        double high = data.optDouble("h", 0.0);
        double low = data.optDouble("l", 0.0);

        String momentum = MomentumModel.evaluate(dp);
        String volatility = VolatilityModel.evaluate(high, low);

        double score = ScoreModel.calculate(dp, high, low);
        String decision = ScoreModel.decision((score));

        return new StockAnalysis(symbol, momentum, volatility, score, decision);
    }
}