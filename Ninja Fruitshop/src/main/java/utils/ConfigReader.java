package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    public static Properties initProperties() {

        Properties prop = new Properties();

        try {

            FileInputStream ip =
                    new FileInputStream(
                            "src/main/resources/config.properties");

            prop.load(ip);

        } catch (IOException e) {

            e.printStackTrace();
        }

        return prop;
    }
}