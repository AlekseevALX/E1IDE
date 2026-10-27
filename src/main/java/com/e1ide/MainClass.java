package com.e1ide;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Properties;

public class MainClass {
    private static final HashMap<String, String> userSettingsMap = new HashMap<>();
    private static final HashMap<String, String> systemPropertiesMap = new HashMap<>();
    private static final String userSettings = "E:\\(+)\\bidzaar\\util\\E1IDE\\E1IDE\\src\\main\\java\\com\\e1ide\\properties/UserSettings.properties";
    private static final String systemProperties = "E:\\(+)\\bidzaar\\util\\E1IDE\\E1IDE\\src\\main\\java\\com\\e1ide\\properties/SystemProperties.properties";
    private static boolean propertiesLoaded = false;

    public static boolean isPropertiesLoaded() {
        return propertiesLoaded;
    }

    static void loadProperties() {

        Properties properties = new Properties();

        try {
            properties.load(new FileInputStream(userSettings));
        } catch (Exception e) {

        }

        for (String name : properties.stringPropertyNames()) {
            userSettingsMap.put(name, properties.getProperty(name));
        }

        properties = new Properties();

        try {
            properties.load(new FileInputStream(systemProperties));
        } catch (Exception e) {

        }

        for (String name : properties.stringPropertyNames()) {
            systemPropertiesMap.put(name, properties.getProperty(name));
        }

        propertiesLoaded = true;

    }

    static void saveProperties() {
        Properties properties = new Properties();
        properties.putAll(userSettingsMap);
        try {
            properties.store(new FileOutputStream(userSettings), null);
        } catch (Exception e) {
            e.printStackTrace();
        }

        properties = new Properties();
        properties.putAll(systemPropertiesMap);

        try {
            properties.store(new FileOutputStream(systemProperties), null);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static HashMap<String, String> getUserSettingsMap() {
        return userSettingsMap;
    }

    public static HashMap<String, String> getSystemPropertiesMap() {
        return systemPropertiesMap;
    }
}
