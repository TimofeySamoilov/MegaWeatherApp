package com.example.megaweatherapp;

import android.content.Context;

import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class URLBuilder {
    private static final String BASE_URL = "https://yandex.ru/pogoda/ru/";

    private final static Map<String, String[]> exceptions = new HashMap<>();
    private static boolean isInitialized = false;

    public static void init(Context context) {
        if (isInitialized) return;

        try {
            InputStream is = context.getAssets().open("city_exceptions.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");
            JSONObject root = new JSONObject(json);
            JSONArray arr = root.getJSONArray("exceptions");

            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                String russian = obj.getString("russian").toLowerCase();
                String urlPart = obj.getString("urlPart");
                String lat = obj.getString("lat");
                String lon = obj.getString("lon");
                exceptions.put(russian, new String[]{urlPart, lat, lon});
            }
            isInitialized = true;
        } catch (Exception e) {
            System.out.println("Error getting exceptions json: " + e.getMessage());
        }
    }

    @NotNull
    public static String buildUrl(String city, String period) {
        String cityLower = city.toLowerCase();
        String cityPart;
        String lat = null;
        String lon = null;

        if (exceptions.containsKey(cityLower)) {
            String[] data = exceptions.get(cityLower);
            cityPart = data[0];
            lat = data[1];
            lon = data[2];
        } else {
            String translitCity = LettersMapper.transliterate(city);
            cityPart = translitCity.toLowerCase()
                    .replace(" ", "-")
                    .replaceAll("-+", "-")
                    .replaceAll("^-|-$", "");
        }

        StringBuilder url = new StringBuilder(BASE_URL + cityPart);

        if (lat != null && lon != null) {
            url.append("?lat=").append(lat).append("&lon=").append(lon);
            if ("tomorrow".equals(period)) {
                url.append("&day=2");
            } else if ("week".equals(period)) {
                url.append("&day=7");
            }
        } else {
            if ("tomorrow".equals(period)) {
                url.append("?day=2");
            } else if ("week".equals(period)) {
                url.append("?day=7");
            }
        }

        return url.toString();
    }
}