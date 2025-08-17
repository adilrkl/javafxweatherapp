package com.example.weatherapp.service;

import com.example.weatherapp.model.Cities;
import com.example.weatherapp.model.WeatherData;
import com.example.weatherapp.util.EnvLoader;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherApiService {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public WeatherData getWeatherData(Cities city) throws IOException, InterruptedException {
        
        String apiKey = EnvLoader.getEnv("OPENWEATHERMAP_API_KEY");
        String apiUrl = EnvLoader.getEnv("OPENWEATHERMAP_API_URL");
        
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IOException("API anahtarı bulunamadı. Lütfen .env dosyasında OPENWEATHERMAP_API_KEY değerini ayarlayın.");
        }
        
        if (apiUrl == null || apiUrl.isEmpty()) {
            throw new IOException("API URL bulunamadı. Lütfen .env dosyasında OPENWEATHERMAP_API_URL değerini ayarlayın.");
        }

        String url = String.format(apiUrl, city.name(), apiKey);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            System.out.println(response.body());

            return objectMapper.readValue(response.body(), WeatherData.class);
        } else if (response.statusCode() == 401) {
            throw new IOException("API Anahtarı geçersiz veya henüz aktif değil. Lütfen kontrol edin.");
        } else {
            throw new IOException("API'den beklenmedik bir yanıt geldi: " + response.statusCode() + " - " + response.body());
        }
    }
}