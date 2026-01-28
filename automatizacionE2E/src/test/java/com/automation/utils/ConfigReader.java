package com.automation.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    static{
        try{
            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null){
                throw new RuntimeException("config.properties no encontrado en src/test/resources");
            }
            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Error cargando config.properties",e);
        }
    }
    public static String get(String key){
        return properties.getProperty(key);
    }
}
