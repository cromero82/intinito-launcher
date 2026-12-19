package com.infinitesoft.launcher;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Versión de producto. Maven la escribe en {@code version.properties} desde {@code pom.xml}.
 */
public final class AppVersion {
    public static final String PRODUCT = "Infinito Services Launcher";
    private static final String VERSION = load();

    private AppVersion() {
    }

    public static String version() {
        return VERSION;
    }

    public static String windowTitle() {
        return PRODUCT + " v." + VERSION;
    }

    private static String load() {
        try (InputStream in = AppVersion.class.getResourceAsStream("version.properties")) {
            if (in == null) {
                return "desconocida";
            }
            Properties properties = new Properties();
            properties.load(in);
            String value = properties.getProperty("version", "").trim();
            if (value.isEmpty() || value.startsWith("${")) {
                return "desconocida";
            }
            return value;
        } catch (IOException e) {
            return "desconocida";
        }
    }
}
