package com.example.dto;

import lombok.Data;

@Data
public class WeatherEntry {
    private WeatherDetail day;
    private WeatherDetail night;

    @Data
    public static class WeatherDetail {
        private String description;
        private String image;
    }
}
