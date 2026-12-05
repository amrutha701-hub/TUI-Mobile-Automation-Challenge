package com.tui.framework.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {
    private static final Properties PROPERTIES = new Properties();
    static {
        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            if (input == null) throw new IllegalStateException("config/config.properties not found");
            PROPERTIES.load(input);
        } catch (Exception e) { throw new ExceptionInInitializerError(e); }
    }
    private ConfigManager() {}
    public static String get(String key) {
        String system = System.getProperty(key);
        if (system != null && !system.isBlank()) return system;
        String env = System.getenv(key.toUpperCase().replace('.', '_'));
        if (env != null && !env.isBlank()) return env;
        return PROPERTIES.getProperty(key, "").trim();
    }
    public static String required(String key) {
        String value = get(key);
        if (value.isBlank()) throw new IllegalStateException("Missing configuration: " + key);
        return value;
    }
    public static boolean bool(String key) { return Boolean.parseBoolean(get(key)); }
}
