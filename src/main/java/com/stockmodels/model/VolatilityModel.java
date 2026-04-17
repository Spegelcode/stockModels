package com.stockmodels.model;

public class VolatilityModel {

    public static String evaluate(double high, double low) {

        double volatility = high - low;

        if (volatility >= 20) {
            return "💥 Extremely high volatility (very risky)";
        }

        if (volatility >= 10) {
            return "⚠ High volatility (risky)";
        }

        if (volatility >= 5) {
            return "📊 Medium volatility";
        }

        return "🟢 Low volatility (stable)";
    }
}