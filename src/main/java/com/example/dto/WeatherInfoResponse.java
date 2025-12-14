package com.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class WeatherInfoResponse {
    private Current current;

    @Data
    public static class Current {
        @JsonProperty("relative_humidity_2m")
        private double relativeHumidity2m;
        @JsonProperty("apparent_temperature")
        private double apparentTemperature;
        @JsonProperty("temperature_2m")
        private double temperature2m;
        @JsonProperty("weather_code")
        private int weatherCode;
    }
}
