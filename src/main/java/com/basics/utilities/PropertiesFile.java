package com.basics.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFile {

    static FileInputStream fis;

    public static String getProperties(String key) throws IOException {
        // Dynamic path configuration to application.properties
        String filepath = System.getProperty("user.dir") + File.separator + "properties" + File.separator + "application.properties";
        
        try {
            fis = new FileInputStream(filepath);
        } catch (FileNotFoundException e) {
            System.err.println("Properties file not found at: " + filepath);
            e.printStackTrace();
        }
        
        Properties prop = new Properties();
        prop.load(fis);
        
        String value = prop.getProperty(key);
        return value;
    }
}
