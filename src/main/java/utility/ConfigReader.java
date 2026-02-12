package utility;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop;
	
	public static Properties loadConfig() {
		try {
			FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
			prop = new Properties();
			prop.load(fis);
		} catch (Exception e) {
			System.out.println("Config file not loaded");
			e.printStackTrace();
		}
		return prop;
	}

	public static String get(String string) {
		return prop.getProperty(string);
	}

}
