package com.stockmodels.model;

public class StockAnalysis {
    public String symbol;
    public String momentum;
    public String volatility;
    public double score;
    public String decision;


    public StockAnalysis(String symbol, String momentum, String volatility, double score, String decision) {
        this.symbol = symbol;
        this.momentum = momentum;
        this.volatility = volatility;
        this.score = score;
        this.decision = decision;
    }
}