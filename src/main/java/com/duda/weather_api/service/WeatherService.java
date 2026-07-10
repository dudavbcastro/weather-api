package com.duda.weather_api.service;

import com.duda.weather_api.dto.WeatherResponse;
import com.duda.weather_api.dto.WeatherApiResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

@Service
public class WeatherService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${weather.api.key}")
    private String API_KEY;

    public WeatherResponse getWeather(String city) {

        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + API_KEY + "&units=metric&lang=pt_br";

        WeatherApiResponse response =
                restTemplate.getForObject(url, WeatherApiResponse.class);

        return new WeatherResponse(
                response.getName(),
                response.getMain().getTemp(),
                response.getMain().getFeels_like(),
                response.getWeather().get(0).getDescription()
        );
    }
}