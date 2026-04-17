package com.stockmodels.api;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class StockMarketAPI {

    // ⚠️ Put your Finnhub API key here
    private static final String API_KEY = "d7fs509r01qqb8rhda2gd7fs509r01qqb8rhda30";

    private static final String BASE_URL = "https://finnhub.io/api/v1/quote?symbol=";

    public JSONObject fetchStockData(String symbol) {

        try {
            String urlString = BASE_URL + symbol + "&token=" + API_KEY;

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();

            if (responseCode != 200) {
                System.out.println("API error for " + symbol);
                return null;
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            return new JSONObject(response.toString());

        } catch (Exception e) {
            System.out.println("Error fetching data for " + symbol);
            e.printStackTrace();
            return null;
        }
    }
}