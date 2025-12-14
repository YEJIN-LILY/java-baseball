package com.example.dto;

import lombok.Data;

@Data
public class WeatherInfo {
    private Double temperature;
    private Double apparentTemperature;
    private String weatherCode;
    private Double relativeHumidity;
    private String summary;
}
