package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop = new Properties();
	
	static {
		try {
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/configs/config.properties");
			prop.load(fis);
		}catch(IOException e) {
			throw new RuntimeException("Failed to load config.properties", e);
		}
	}
	
	public static String get(String key) {
		
		return prop.getProperty(key);
	}
	
	public static String get(String key, String defaultValue) {
		return prop.getProperty(key, defaultValue);
	}

}
