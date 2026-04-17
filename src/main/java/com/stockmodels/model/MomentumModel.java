package com.stockmodels.model;

public class MomentumModel {

    public static String evaluate(double changePercent) {

        if (changePercent >= 5) {
            return "🚀 Extremely strong bullish momentum";
        }

        if (changePercent >= 2) {
            return "📈 Strong bullish momentum";
        }

        if (changePercent >= 0.5) {
            return "👍 Mild bullish momentum";
        }

        if (changePercent <= -5) {
            return "💥 Extremely strong bearish momentum";
        }

        if (changePercent <= -2) {
            return "📉 Strong bearish momentum";
        }

        if (changePercent <= -0.5) {
            return "👎 Mild bearish momentum";
        }

        return "↔ No clear momentum";
    }
}