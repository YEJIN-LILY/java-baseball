package com.example.controller;

import com.example.dto.WeatherInfo;
import com.example.service.WeatherService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;
    @GetMapping
    public WeatherInfo getWeatherInfo(String city) {
        return weatherService.getWeatherInfo(city);
    }
}
