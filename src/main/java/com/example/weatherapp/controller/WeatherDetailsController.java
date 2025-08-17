package com.example.weatherapp.controller;

import com.example.weatherapp.model.Cities;
import com.example.weatherapp.model.WeatherData;
import com.example.weatherapp.service.WeatherApiService;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.util.Locale;

public class WeatherDetailsController {

    @FXML private Label cityLabel;
    @FXML private Label temperatureLabel;
    @FXML private Label windSpeedLabel;
    @FXML private ProgressIndicator loadingIndicator;
    @FXML private VBox weatherDataBox;
    @FXML private Label descriptionLabel;
    @FXML private ImageView weatherIconView;
    private final WeatherApiService apiService = new WeatherApiService();
    private static final String ICON_URL_PATTERN = "https://openweathermap.org/img/wn/%s@2x.png";
    public void loadWeatherForCity(Cities city) {
        cityLabel.setText(city.toString());

        Task<WeatherData> loadDataTask = new Task<>() {
            @Override
            protected WeatherData call() throws Exception {
                return apiService.getWeatherData(city);
            }
        };

        loadDataTask.setOnSucceeded(event -> {
            WeatherData data = loadDataTask.getValue();
            updateUI(data);
        });

        loadDataTask.setOnFailed(event -> {
            Throwable ex = loadDataTask.getException();
            ex.printStackTrace();
            showError("Hava durumu verisi alınamadı: " + ex.getMessage());
        });

        new Thread(loadDataTask).start();
    }

    private void updateUI(WeatherData data) {
        loadingIndicator.setVisible(false);
        weatherDataBox.setVisible(true);
        weatherIconView.setVisible(true);

        if (data.getWeather() != null && !data.getWeather().isEmpty()) {
            String description = data.getWeather().get(0).getDescription();
            descriptionLabel.setText("Durum: " + description.substring(0, 1).toUpperCase(Locale.forLanguageTag("tr")) + description.substring(1));
        }
        String iconCode = data.getWeather().get(0).getIcon();
        System.out.println(iconCode + data.getWeather().get(0).getIcon()+"test");
        if (iconCode != null && !iconCode.isEmpty()) {
            String iconUrl = String.format(ICON_URL_PATTERN, iconCode);
            Image iconImage = new Image(iconUrl, true);
            weatherIconView.setImage(iconImage);
            System.out.println(iconUrl);
        }

        if (data.getMain() != null) {
            temperatureLabel.setText(String.format("Sıcaklık: %.1f °C", data.getMain().getTemp()));
        }

        if (data.getWind() != null) {
            double windSpeedKmh = data.getWind().getSpeed() * 3.6;
            windSpeedLabel.setText(String.format("Rüzgar Hızı: %.1f km/s", windSpeedKmh));
        }
    }

    private void showError(String message) {
        loadingIndicator.setVisible(false);
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hata");
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
}