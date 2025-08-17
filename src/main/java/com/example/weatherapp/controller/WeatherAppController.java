package com.example.weatherapp.controller;

import com.example.weatherapp.model.Cities;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class WeatherAppController implements Initializable {

    @FXML private ComboBox<Cities> cityComboBox;
    @FXML private Label resultLabel;
    @FXML private Button getWeatherButton;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cityComboBox.getItems().addAll(Cities.values());
    }

    @FXML
    private void handleCitySelection() {
        Cities selectedCity = cityComboBox.getValue();
        if (selectedCity != null) {
            resultLabel.setText("Seçilen şehir: " + selectedCity.toString());
            getWeatherButton.setDisable(false);
        }
    }

    @FXML
    private void handleGetWeatherButton() {
        Cities selectedCity = cityComboBox.getValue();
        if (selectedCity == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/weatherapp/WeatherDetailsView.fxml"));
            Parent root = loader.load();

            WeatherDetailsController detailsController = loader.getController();
            detailsController.loadWeatherForCity(selectedCity);

            Stage stage = new Stage();
            stage.setTitle(selectedCity.toString() + " Hava Durumu");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}