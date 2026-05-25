package com.stockmodels.external;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class FinnhubService {

    @Value("${finnhub.api.key}")
    private String apiKey;

    private static final String BASE_URL = "https://finnhub.io/api/v1/quote?symbol=";

    public JSONObject fetchStockData(String symbol) {

        try {
            String urlString = BASE_URL + symbol + "&token=" + apiKey;

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();

            if (responseCode != 200) {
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
            return null;
        }
    }
}