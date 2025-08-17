package com.example.weatherapp.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class EnvLoader {
    private static final Map<String, String> envVars = new HashMap<>();
    private static boolean loaded = false;

    public static void loadEnv() {
        if (loaded) return;
        
        try {
            Path envFile = Path.of(".env");
            if (Files.exists(envFile)) {
                Files.readAllLines(envFile).forEach(line -> {
                    if (!line.trim().isEmpty() && !line.startsWith("#") && line.contains("=")) {
                        String[] parts = line.split("=", 2);
                        if (parts.length == 2) {
                            envVars.put(parts[0].trim(), parts[1].trim());
                        }
                    }
                });
            }
        } catch (IOException e) {
            System.err.println(".env dosyası okunamadı: " + e.getMessage());
        }
        loaded = true;
    }

    public static String getEnv(String key) {
        loadEnv();
        return envVars.getOrDefault(key, System.getenv(key));
    }
} 