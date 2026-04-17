package com.stockmodels.model;

public class ScoreModel {

    public static double calculate(double changePercent, double high, double low) {

        // 📊 normalize volatility into percentage
        double volatilityPercent = ((high - low) / low) * 100;

        double score = 0;

        // 📈 momentum weight
        score += changePercent * 2;

        // ⚠ risk penalty (normalized)
        score -= volatilityPercent * 0.8;

        return score;
    }

    public static String decision(double score) {

        if (score >= 6) return "🚀 STRONG BUY";
        if (score >= 2) return "📈 BUY";
        if (score >= -2) return "↔ HOLD";

        return "📉 SELL";
    }
}