package com.example.weatherapp.model;

public enum Cities {
    Istanbul("İstanbul"),Ankara("Ankara"),Eskisehir("Eskişehir"),London("London"),;
    private final String displayName;

    Cities(String displayName) {
        this.displayName = displayName;
    }
    @Override
    public String toString() {
        return this.displayName;
    }
}
