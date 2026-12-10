package com.epam.training.denis_siromlya.practical_task_4.utils;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigurationManager {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigurationManager.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input != null) {
                PROPERTIES.load(input);
            } else {
                throw new IllegalStateException(
                        "config.properties was not found in test resources"
                );
            }

        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigurationManager() {
    }

    public static String get(String key) {
        String systemProperty = System.getProperty(key);

        if (systemProperty != null) {
            return systemProperty;
        }

        return PROPERTIES.getProperty(key);
    }

    public static String getRequired(String key) {
        String value = get(key);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Required configuration property is missing: " + key
            );
        }

        return value;
    }

    public static int getInt(String key) {
        return Integer.parseInt(getRequired(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(getRequired(key));
    }
}