package drivers.browsers.browserOptions;

import org.openqa.selenium.firefox.FirefoxOptions;

import base.ConfigReader;

public class FirefoxOptionManger implements OptionManager<FirefoxOptions> {

	@Override
	public FirefoxOptions getOptions() {
		FirefoxOptions options = new FirefoxOptions();
		if(isEnabled("headless")) {
			options.addArguments("-headless");
		}
		if (isEnabled("incognito")) {
			options.addArguments("-private");
		}


		return options;
	}
	
	private boolean isEnabled(String key) {
		String value = System.getProperty(key);
		if(value == null) {
			value = ConfigReader.get(key,"false");
		}
		return value.equalsIgnoreCase("true");
	}

}
