package com.example.weatherapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherData {

    // JSON'daki "weather" bir dizi olduğu için List<> kullanıyoruz.
    @JsonProperty("weather")
    private List<WeatherDescription> weather;

    // JSON'daki "main" nesnesi
    @JsonProperty("main")
    private MainDetails main;

    // JSON'daki "wind" nesnesi
    @JsonProperty("wind")
    private WindDetails wind;

    // Getter ve Setter'lar
    public List<WeatherDescription> getWeather() { return weather; }
    public void setWeather(List<WeatherDescription> weather) { this.weather = weather; }

    public MainDetails getMain() { return main; }
    public void setMain(MainDetails main) { this.main = main; }

    public WindDetails getWind() { return wind; }
    public void setWind(WindDetails wind) { this.wind = wind; }


    //--- İç İçe Statik Sınıflar ---

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WeatherDescription {
        @JsonProperty("description")
        private String description;
        @JsonProperty("icon")
        private String icon;
        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }




    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MainDetails {
        @JsonProperty("temp")
        private double temp;

        public double getTemp() { return temp; }
        public void setTemp(double temp) { this.temp = temp; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WindDetails {
        @JsonProperty("speed")
        private double speed;

        public double getSpeed() { return speed; }
        public void setSpeed(double speed) { this.speed = speed; }
    }

}