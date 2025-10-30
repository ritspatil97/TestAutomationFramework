package com.utility;

import com.constants.Env;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtil {

    public static String redProperty(Env env, String propertyName) {
        File propFile = new File(System.getProperty("user.dir")+"/config/"+env+".properties");
        FileReader fileReader = null;
        Properties prop = new Properties();
        try {
            fileReader = new FileReader(propFile);
            prop.load(fileReader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        String value = prop.getProperty(propertyName.toUpperCase());
        return value;
    }
}
