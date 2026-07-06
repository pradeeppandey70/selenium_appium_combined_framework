package drivers.factory;

import org.openqa.selenium.WebDriver;

import base.ConfigReader;
import drivers.browsers.BrowserManager;

public class DriverFactory {
	
	public static WebDriver createDriver() {
		String executionType = System.getProperty("executionType");
		if(executionType == null || executionType.isEmpty()) {
			executionType = ConfigReader.get("executionType", "Web");
		}
		
		switch(executionType.toLowerCase()) {
		case "web":
			String browser = System.getProperty("browser");
			if(browser == null || browser.isEmpty()) {
				browser = ConfigReader.get("browser", "chrome");
			}
			BrowserManager browserManager = BrowserFactory.getBrowser(browser);
			return browserManager.createDriver();
			
		case "mobile":
			throw new UnsupportedOperationException("Mobile not Implemented");
			
		default:
			throw new RuntimeException("invalid execution type");
			
		}
		
	}

}
