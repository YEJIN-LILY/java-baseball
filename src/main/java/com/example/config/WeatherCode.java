package com.example.config;

import com.example.dto.WeatherEntry;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.InputStream;
import java.util.Map;

public class WeatherCode {
    private final Map<Integer, WeatherEntry> weatherMap;

    public WeatherCode() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getClassLoader()
                    .getResourceAsStream("description.json");
            this.weatherMap = mapper.readValue(is, new TypeReference<>() {
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to load weather code JSON", e);
        }
    }

    public String getDescription(int code) {
        WeatherEntry entry = weatherMap.get(code);
        return entry != null ? entry.getDay().getDescription() : "Unknown";
    }
}
