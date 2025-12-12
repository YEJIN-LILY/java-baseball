package com.example.dto;

import lombok.Data;

@Data
public class WeatherInfoResponse {
    private Current current;

    @Data
    public static class Current {
        private double relativeHumidity;
        private double apparentTemperature;
        private double temperature;
        private int weatherCode;
    }
}
