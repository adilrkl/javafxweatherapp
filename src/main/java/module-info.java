module com.example.weatherapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
   // requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires com.fasterxml.jackson.databind;
    requires java.net.http;

    opens com.example.weatherapp to javafx.fxml;
    opens com.example.weatherapp.model to com.fasterxml.jackson.databind;
    exports com.example.weatherapp;
    exports com.example.weatherapp.controller;
    opens com.example.weatherapp.controller to javafx.fxml;
}