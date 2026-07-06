package drivers.browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import drivers.browsers.browserOptions.ChromeOptionManger;
import drivers.browsers.browserOptions.OptionManager;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ChromeBrowser implements BrowserManager {

	@Override
	public WebDriver createDriver() {
		WebDriverManager.chromedriver().setup();
		OptionManager<ChromeOptions> optionManager = new ChromeOptionManger();
		ChromeOptions option = optionManager.getOptions();
		return new ChromeDriver(option);
	}

}
