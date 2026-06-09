package com.stockmodels.dto;

public class StockAnalysisResponse {

    private String symbol;
    private double currentPrice;
    private double previousClose;
    private double priceChange;
    private double percentChange;
    private String recommendation;
    private Long id;

    public StockAnalysisResponse(String symbol, double currentPrice, double previousClose,
                                 double priceChange, double percentChange, String recommendation) {
        this.symbol = symbol;
        this.currentPrice = currentPrice;
        this.previousClose = previousClose;
        this.priceChange = priceChange;
        this.percentChange = percentChange;
        this.recommendation = recommendation;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getPreviousClose() {
        return previousClose;
    }

    public double getPriceChange() {
        return priceChange;
    }

    public double getPercentChange() {
        return percentChange;
    }

    public String getRecommendation() {
        return recommendation;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;

    }
}