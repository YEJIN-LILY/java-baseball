package com.example.dto;

import lombok.Data;

@Data
public class WeatherInfo {
    private Double temperature;
    private Double apparentTemperature;
    private Integer weatherCode;
    private Double relativeHumidity;
}
