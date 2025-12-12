package com.example.service;

import com.example.dto.GeoCodingResponse;
import com.example.dto.WeatherInfo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
@Transactional
@AllArgsConstructor
public class WeatherService {

    private final RestTemplate restTemplate;

    public WeatherInfo getWeatherInfo(String city) {
        // 1. 위도, 경도 조회
        GeoCodingResponse location = getLocation(city);
    }

    private GeoCodingResponse getLocation(String city) {
        String url = String.format(
                "https://geocoding-api.open-meteo.com/v1/search?name=%s&count=1&language=en&format=json",
                city
        );

        return restTemplate.getForObject(url, GeoCodingResponse.class);
    }
}
