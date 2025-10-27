package Utils;

import Constants.FrameworkConstants;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyLoader {

    public static final String configFilePath = System.getProperty("user.dir")+"\\resources\\Config.properties";
    private static final Properties props = new Properties();

    static {
        FileInputStream fs = null;
        try{
            fs = new FileInputStream(configFilePath);
//            System.out.println("file path in static block is "+configFilePath);
            props.load(fs);
//            System.out.println(props.toString());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                fs.close();
            } catch (IOException e) {
                throw new RuntimeException("Failed to load properties file", e);
            }
        }
    }

    public static String getProperty(String key){
        return props.getProperty(key);
    }
}
