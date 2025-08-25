package com.booknest.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Database configuration class to manage database connection properties
 * Loads configuration from properties file or environment variables
 */
public class DatabaseConfig {
    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "database.properties";
    
    static {
        loadProperties();
    }
    
    private static void loadProperties() {
        try (InputStream input = DatabaseConfig.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not load " + CONFIG_FILE + ", using default values");
        }
    }
    
    public static String getUrl() {
        return getProperty("db.url", "jdbc:mysql://localhost:3306/booknest");
    }
    
    public static String getUsername() {
        return getProperty("db.username", "root");
    }
    
    public static String getPassword() {
        return getProperty("db.password", "");
    }
    
    public static int getMaxPoolSize() {
        return Integer.parseInt(getProperty("db.maxPoolSize", "10"));
    }
    
    public static int getConnectionTimeout() {
        return Integer.parseInt(getProperty("db.connectionTimeout", "30000"));
    }
    
    private static String getProperty(String key, String defaultValue) {
        // First try environment variable
        String envValue = System.getenv(key.toUpperCase().replace(".", "_"));
        if (envValue != null && !envValue.trim().isEmpty()) {
            return envValue;
        }
        
        // Then try system property
        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.trim().isEmpty()) {
            return sysValue;
        }
        
        // Finally try properties file
        return properties.getProperty(key, defaultValue);
    }
}
