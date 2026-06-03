package com.auto;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class ConfigManager {
    // configs: from the properties file, from the command line
    private static Map<String, String> configs;

    private static List<String> prefixes = Arrays.asList("auto.",
            "bsstack.",
            "chrome.",
            "firefox.",
            "safari.",
            "edge.");

    public static Map<String, String> getPropertiesFromCommandLine() {
        Map<String, String> cliConfigs = new HashMap<>();
        // load all properties from command line
        Properties cliProperties = System.getProperties(); // get all system properties

        Set<String> keys = cliProperties.stringPropertyNames();
        for (String key : keys) {
            // filter properties by prefix
            String prefix = key.substring(0, key.indexOf(".") + 1);
            if (prefixes.contains(prefix)) {
                String value = cliProperties.getProperty(key);
                cliConfigs.put(key, value);
            }
        }

        return cliConfigs;
    }

    public static Map<String, String> getPropertiesFromPropertiesFile() {
        Map<String, String> configsFromFile = new HashMap<>();

        // load all properties from properties file
        Properties props = new Properties();
        String propertyFileName = "automation.properties";
        String propertyFilePath = System.getProperty("user.dir") + "/src/test/resources/" + propertyFileName;
        try (InputStream input = new FileInputStream(propertyFilePath)) {
            props.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        Set<String> keys = props.stringPropertyNames();
        for (String key : keys) {
            String value = props.getProperty(key);
            configsFromFile.put(key, value);
        }
        return configsFromFile;
    }

    public static Map<String, String> getConfigs() {
        if (configs == null) {
            // load all configs from file
            Map<String, String> configsFromFile = getPropertiesFromPropertiesFile();

            // and command line
            Map<String, String> cliConfigs = getPropertiesFromCommandLine();

            configs = new HashMap<>();
            configs.putAll(configsFromFile);
            configs.putAll(cliConfigs);
        }
        return configs;
    }

    public static String get(String key) {
        if (configs == null) {
            getConfigs();
        }
        return configs.get(key);
    }
}
