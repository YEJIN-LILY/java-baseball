package com.example.service;

import com.example.config.WeatherCode;
import com.example.dto.GeoCodingResponse;
import com.example.dto.WeatherInfo;
import com.example.dto.WeatherInfoResponse;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;


@Service
@Transactional
@AllArgsConstructor
public class WeatherService {

    private final RestTemplate restTemplate;
    private final WeatherCode weatherCode;

    public WeatherInfo getWeatherInfo(String city) {
        WeatherInfo weatherInfo = new WeatherInfo();

        // 1. 위도, 경도 조회
        GeoCodingResponse location = getLocation(city);

        // 2. 날씨 정보 조회
        double latitude = location.getResults().get(0).getLatitude();
        double longitude = location.getResults().get(0).getLongitude();
        WeatherInfoResponse weatherInfoResponse = getWeatherInfo(latitude, longitude);

        // 3. 한 줄 요약
        String summary = getSummary(city, weatherInfoResponse);

        // 4. 리턴
        weatherInfo.setTemperature(weatherInfoResponse.getCurrent().getTemperature2m());
        weatherInfo.setApparentTemperature(weatherInfoResponse.getCurrent().getApparentTemperature());
        weatherInfo.setWeatherCode(weatherCode.getDescription(weatherInfoResponse.getCurrent().getWeatherCode()));
        weatherInfo.setRelativeHumidity(weatherInfoResponse.getCurrent().getRelativeHumidity2m());
        weatherInfo.setSummary(summary);

        return weatherInfo;
    }

    private String getSummary(String city, WeatherInfoResponse weatherInfoResponse) {
        String description = weatherCode.getDescription(weatherInfoResponse.getCurrent().getWeatherCode());

        return String.format(
                "The temperature of %s is %.1f, apparent temperature is %.1f, and the weather is %s",
                city,
                weatherInfoResponse.getCurrent().getTemperature2m(),
                weatherInfoResponse.getCurrent().getApparentTemperature(),
                description);
    }

    private GeoCodingResponse getLocation(String city) {
        String url = String.format(
                "https://geocoding-api.open-meteo.com/v1/search?name=%s&count=1&language=en&format=json",
                city
        );

        return restTemplate.getForObject(url, GeoCodingResponse.class);
    }

    private WeatherInfoResponse getWeatherInfo(double latitude, double longitude) {
        String url = "https://api.open-meteo.com/v1/forecast"
                + "?latitude=" + latitude
                + "&longitude=" + longitude
                + "&hourly=temperature_2m"
                + "&current=relative_humidity_2m,apparent_temperature,temperature_2m,weather_code";

        return restTemplate.getForObject(url, WeatherInfoResponse.class);
    }
}
