package drivers.browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import drivers.browsers.browserOptions.EdgeOptionManager;
import drivers.browsers.browserOptions.OptionManager;
import io.github.bonigarcia.wdm.WebDriverManager;

public class EdgeBrowser implements BrowserManager {

	@Override
	public WebDriver createDriver() {
		WebDriverManager.edgedriver().setup();
		OptionManager<EdgeOptions> optionManager = new EdgeOptionManager();
		EdgeOptions options = optionManager.getOptions();
		return new EdgeDriver(options);
	}

}
