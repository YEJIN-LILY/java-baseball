package com.example.service;

import com.example.config.WeatherCode;
import com.example.dto.GeoCodingResponse;
import com.example.dto.WeatherInfo;
import com.example.dto.WeatherInfoResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @InjectMocks
    private WeatherService weatherService;
    @Mock
    private RestTemplate restTemplate;
    @Mock
    private WeatherCode weatherCode;
    @Test
    void getWeatherInfo() {
        // given
        String city = "seoul";

        // GeoCodingResponse mock
        GeoCodingResponse.Result result = new GeoCodingResponse.Result();
        result.setLatitude(37.566);
        result.setLongitude(126.9784);

        GeoCodingResponse geoCodingResponse = new GeoCodingResponse();
        geoCodingResponse.setResults(List.of(result));

        when(restTemplate.getForObject(anyString(), org.mockito.ArgumentMatchers.eq(GeoCodingResponse.class)))
                .thenReturn(geoCodingResponse);

        // WeatherInfoResponse mock
        WeatherInfoResponse.Current current = new WeatherInfoResponse.Current();
        current.setTemperature2m(18.1);
        current.setApparentTemperature(17.3);
        current.setRelativeHumidity2m(42);
        current.setWeatherCode(1);

        WeatherInfoResponse weatherInfoResponse = new WeatherInfoResponse();
        weatherInfoResponse.setCurrent(current);

        when(restTemplate.getForObject(anyString(), org.mockito.ArgumentMatchers.eq(WeatherInfoResponse.class)))
                .thenReturn(weatherInfoResponse);

        // weatherCode mock
        when(weatherCode.getDescription(1)).thenReturn("Sunny");

        // when
        WeatherInfo weatherInfo = weatherService.getWeatherInfo(city);

        // then
        assertThat(weatherInfo.getTemperature()).isEqualTo(18.1);
        assertThat(weatherInfo.getApparentTemperature()).isEqualTo(17.3);
        assertThat(weatherInfo.getRelativeHumidity()).isEqualTo(42);
        assertThat(weatherInfo.getWeatherCode()).isEqualTo("Sunny");

        assertThat(weatherInfo.getSummary())
                .contains("seoul")
                .contains("18.1")
                .contains("Sunny");
    }
}