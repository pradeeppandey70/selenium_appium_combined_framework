package drivers.factory;

import drivers.browsers.BrowserManager;
import drivers.browsers.ChromeBrowser;
import drivers.browsers.EdgeBrowser;
import drivers.browsers.FirefoxBrowser;

public class BrowserFactory {
	
	public static BrowserManager getBrowser(String browserName) {
		
		switch(browserName.toLowerCase()) {
		case "chrome":
			return new ChromeBrowser();
			
		case "firefox":
			return new FirefoxBrowser();
			
		case "edge":
			return new EdgeBrowser();
			
		default:
			throw new RuntimeException(
                    "Unsupported Browser : "
                            + browserName);
		
		}
	}

}
