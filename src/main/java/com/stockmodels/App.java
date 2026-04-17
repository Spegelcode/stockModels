package com.stockmodels;

import com.stockmodels.model.StockAnalysis;
import com.stockmodels.service.StockAnalysisService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StockAnalysisService service = new StockAnalysisService();

        while (true) {

            System.out.println("\n📊 STOCK ANALYZER");
            System.out.print("Enter stock (or EXIT): ");

            String symbol = scanner.nextLine();

            if (symbol.equalsIgnoreCase("exit")) {
                break;
            }

            StockAnalysis result = service.analyze(symbol);

            if (result == null) {
                System.out.println("❌ No data found for " + symbol);
                continue;
            }

            System.out.println("\n📊 ANALYSIS FOR " + result.symbol.toUpperCase());
            System.out.println("--------------------------------");
            System.out.println("Momentum   : " + result.momentum);
            System.out.println("Volatility : " + result.volatility);
            System.out.println("Score      : " + result.score);
            System.out.println("Decision   : " + result.decision);
        }

        scanner.close();
    }
}