package drivers.browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import drivers.browsers.browserOptions.FirefoxOptionManger;
import drivers.browsers.browserOptions.OptionManager;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FirefoxBrowser implements BrowserManager {

	@Override
	public WebDriver createDriver() {
		WebDriverManager.firefoxdriver().setup();
		OptionManager<FirefoxOptions> optionManager = new FirefoxOptionManger();
		FirefoxOptions options = optionManager.getOptions();
		return new FirefoxDriver(options);
	}

}
